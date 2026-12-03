
package com.example.studymateai

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

import kotlinx.coroutines.flow.Flow


// ========================================
// 문제 풀이 기록 데이터
// ========================================

@Entity(tableName = "quiz_attempts")
data class QuizAttempt(

    // 문제 풀이 기록 번호
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // 연결된 학습 기록 번호
    val recordId: Long,

    // 공부한 과목
    val subject: String,

    // 학습 개념
    val concept: String,

    // AI가 생성한 문제
    val question: String,

    // 실제 정답
    val answer: String,

    // AI가 생성한 해설
    val explanation: String,

    // 사용자가 입력한 답안
    val userAnswer: String,

    // 정답 여부
    val correct: Boolean,

    // 문제를 푼 날짜와 시간
    val timestamp: Long = System.currentTimeMillis()
)


// ========================================
// 문제 풀이 데이터베이스 접근
// ========================================

@Dao
interface AttemptDao {

    // 문제 풀이 결과 저장
    @Insert
    suspend fun insert(attempt: QuizAttempt)

    // 전체 문제 풀이 기록 조회
    @Query(
        "SELECT * FROM quiz_attempts ORDER BY timestamp DESC"
    )
    fun all(): Flow<List<QuizAttempt>>
}
