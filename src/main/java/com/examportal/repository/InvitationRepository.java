package com.examportal.repository;

import com.examportal.model.Exam;
import com.examportal.model.Invitation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvitationRepository extends JpaRepository<Invitation, Long> {

    List<Invitation> findByCandidateEmail(String email);

    List<Invitation> findByExam(Exam exam);
}