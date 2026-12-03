package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                )
                    .addCallback(SeedDatabaseCallback())
                    .build()
                    .also { INSTANCE = it }
            }
    }

    private class SeedDatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    val dao = database.studentDao()
                    dao.insert(Student(name = "Juan Dela Cruz", course = "BSIT", yearLevel = 3))
                    dao.insert(Student(name = "Maria Clara", course = "BSCS", yearLevel = 2))
                    dao.insert(Student(name = "Jose Rizal", course = "BSIS", yearLevel = 4))
                    dao.insert(Student(name = "Andres Bonifacio", course = "BSIT", yearLevel = 1))
                    dao.insert(Student(name = "Gabriela Silang", course = "BSCpE", yearLevel = 3))
                }
            }
        }
    }
}