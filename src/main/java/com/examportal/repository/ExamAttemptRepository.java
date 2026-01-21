package com.examportal.repository;

import com.examportal.model.Exam;
import com.examportal.model.ExamAttempt;
import com.examportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Long> {

    List<ExamAttempt> findByCandidate(User candidate);

    Optional<ExamAttempt> findByCandidateAndExam(User candidate, Exam exam);
}