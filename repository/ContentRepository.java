package com.samvidhan.connect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samvidhan.connect.model.Content;

public interface ContentRepository extends JpaRepository<Content, Long> {
}