package com.example.demoproject.data.local

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `profile` (" +
                    "`id` INTEGER NOT NULL, " +
                    "`codeforcesHandle` TEXT NOT NULL, " +
                    "`leetcodeUsername` TEXT NOT NULL, " +
                    "PRIMARY KEY(`id`))"
        )
    }
}

val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `stats` (" +
                    "`platform` TEXT NOT NULL, " +
                    "`handle` TEXT NOT NULL, " +
                    "`solved` INTEGER NOT NULL, " +
                    "`updatedAtMillis` INTEGER NOT NULL, " +
                    "PRIMARY KEY(`platform`))"
        )
    }
}