
package com.example.studymateai

import android.content.Context

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration

import androidx.sqlite.db.SupportSQLiteDatabase


// ========================================
// Room 데이터베이스 설정
// ========================================

@Database(

    entities = [
        StudyRecord::class,
        QuizAttempt::class
    ],

    version = 2,

    exportSchema = false
)

abstract class StudyDatabase : RoomDatabase() {

    // 학습 기록 데이터베이스 연결
    abstract fun studyRecordDao(): StudyRecordDao

    // 문제 풀이 데이터베이스 연결
    abstract fun attemptDao(): AttemptDao


    companion object {

        @Volatile
        private var INSTANCE: StudyDatabase? = null


        // ========================================
        // 데이터베이스 버전 1 → 버전 2 변경
        // 기존 학습 기록을 유지하면서 테이블 추가
        // ========================================

        private val MIGRATION_1_2 = object : Migration(1, 2) {

            override fun migrate(db: SupportSQLiteDatabase) {

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS quiz_attempts (

                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,

                        recordId INTEGER NOT NULL,

                        subject TEXT NOT NULL,

                        concept TEXT NOT NULL,

                        question TEXT NOT NULL,

                        answer TEXT NOT NULL,

                        explanation TEXT NOT NULL,

                        userAnswer TEXT NOT NULL,

                        correct INTEGER NOT NULL,

                        timestamp INTEGER NOT NULL

                    )
                    """.trimIndent()
                )
            }
        }


        // ========================================
        // 데이터베이스 생성
        // ========================================

        fun getDatabase(context: Context): StudyDatabase {

            return INSTANCE ?: synchronized(this) {

                INSTANCE ?: Room.databaseBuilder(

                    context.applicationContext,

                    StudyDatabase::class.java,

                    "studymate_database"

                )

                    // 기존 데이터베이스 유지
                    .addMigrations(MIGRATION_1_2)

                    // 데이터베이스 생성
                    .build()

                    .also {

                        INSTANCE = it
                    }
            }
        }
    }
}
