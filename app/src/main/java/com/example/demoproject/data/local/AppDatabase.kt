package com.example.demoproject.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.demoproject.data.local.dao.ProfileDao
import com.example.demoproject.data.local.dao.RevisionLinkDao
import com.example.demoproject.data.local.dao.StatsDao
import com.example.demoproject.data.local.entity.ProfileEntity
import com.example.demoproject.data.local.entity.RevisionLinkEntity
import com.example.demoproject.data.local.entity.StatsEntity

@Database(entities = [RevisionLinkEntity::class, ProfileEntity::class, StatsEntity::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun revisionLinkDao(): RevisionLinkDao
    // TODO 2: profileDao(), following the same pattern
    abstract fun profileDao(): ProfileDao
    abstract fun statsDao(): StatsDao
}