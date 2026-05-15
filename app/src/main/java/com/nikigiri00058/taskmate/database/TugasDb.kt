package com.nikigiri00058.taskmate.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nikigiri00058.taskmate.model.Tugas


@Database(entities = [Tugas ::class ], version = 3, exportSchema = false)
abstract class TugasDb : RoomDatabase() {
    abstract val  dao : TugasDao
    companion object {
        @Volatile
        private var INSTANCE: TugasDb? = null
        fun getInstance(context: Context): TugasDb {
            synchronized(this) {
                var  instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        TugasDb::class.java,
                        "tugas_db"
                    )
                        .fallbackToDestructiveMigration()
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}