package com.example.demoproject.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.demoproject.data.local.dao.RevisionLinkDao
import com.example.demoproject.data.local.entity.RevisionLinkEntity

@Database(entities = [RevisionLinkEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun revisionLinkDao(): RevisionLinkDao
}