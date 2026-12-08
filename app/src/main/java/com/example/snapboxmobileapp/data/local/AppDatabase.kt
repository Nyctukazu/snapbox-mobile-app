package com.example.snapboxmobileapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        CategoryEntity::class,
        AssetEntity::class,
        HolderEntity::class,
        AssignmentEntity::class,
        RepairLogEntity::class,
        ActivityEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    companion object {
        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE holders ADD COLUMN photoUri TEXT")
            }
        }
        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE assets ADD COLUMN photoUri TEXT")
            }
        }
    }

    abstract fun assetDao(): AssetDao
    abstract fun assignmentDao(): AssignmentDao
    abstract fun holderDao(): HolderDao
    abstract fun categoryDao(): CategoryDao
    abstract fun activityDao(): ActivityDao
    abstract fun repairDao(): RepairDao
    abstract fun repairLogDao(): RepairLogDao
}
