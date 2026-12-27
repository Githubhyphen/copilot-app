package com.yourapp.copilot.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

@Dao
interface CopilotDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertParkedSpot(spot: ParkedSpotEntity)

    @Query("SELECT * FROM last_parked_spot WHERE id = 1")
    suspend fun getParkedSpot(): ParkedSpotEntity?

    @Insert
    suspend fun insertReminder(reminder: ReminderEntity): Long

    @Query("SELECT * FROM reminders WHERE deletedAtMillis IS NULL ORDER BY whenMillis ASC")
    suspend fun getActiveReminders(): List<ReminderEntity>

    @Query("UPDATE reminders SET deletedAtMillis = :nowMillis WHERE id = :id")
    suspend fun softDeleteReminder(id: Long, nowMillis: Long)

    @Query("DELETE FROM reminders WHERE deletedAtMillis IS NOT NULL AND deletedAtMillis < :cutoffMillis")
    suspend fun purgeExpiredReminders(cutoffMillis: Long)

    @Insert
    suspend fun insertEmergencyContact(contact: EmergencyContactEntity): Long

    @Query("SELECT * FROM emergency_contacts")
    suspend fun getEmergencyContacts(): List<EmergencyContactEntity>
}

@Database(
    entities = [ParkedSpotEntity::class, ReminderEntity::class, EmergencyContactEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CopilotDatabase : RoomDatabase() {
    abstract fun dao(): CopilotDao

    companion object {
        @Volatile
        private var INSTANCE: CopilotDatabase? = null

        fun getInstance(context: Context): CopilotDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    CopilotDatabase::class.java,
                    "copilot_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
