
package com.example.studymateai

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

import kotlinx.coroutines.flow.Flow

@Dao
interface StudyRecordDao {

    // 학습 기록 저장
    // 저장된 학습 기록의 번호를 반환
    @Insert
    suspend fun insert(record: StudyRecord): Long

    // 최신 학습 기록부터 불러오기
    @Query(
        "SELECT * FROM study_records ORDER BY timestamp DESC"
    )
    fun getAllRecords(): Flow<List<StudyRecord>>

    // 전체 학습 횟수 확인
    @Query(
        "SELECT COUNT(*) FROM study_records"
    )
    suspend fun getStudyCount(): Int
}
