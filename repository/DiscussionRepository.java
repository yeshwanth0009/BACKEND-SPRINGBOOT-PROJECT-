package com.samvidhan.connect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samvidhan.connect.model.Discussion;

public interface DiscussionRepository extends JpaRepository<Discussion, Long> {
}