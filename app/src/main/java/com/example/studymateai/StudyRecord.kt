
package com.example.studymateai

import androidx.room.Entity
import androidx.room.PrimaryKey

// 사용자 학습 기록 데이터
@Entity(tableName = "study_records")
data class StudyRecord(

    // 학습 기록 번호
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // 공부한 과목
    val subject: String,

    // 시험까지 남은 일수
    val examDays: Int,

    // 어려운 개념
    val weakConcept: String,

    // AI가 생성한 학습 내용
    val aiResponse: String,

    // 학습 날짜 및 시간
    val timestamp: Long = System.currentTimeMillis()
)
