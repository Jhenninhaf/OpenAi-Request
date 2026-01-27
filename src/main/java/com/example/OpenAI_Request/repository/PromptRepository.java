package com.example.OpenAI_Request.repository;

import com.example.OpenAI_Request.domain.PromptEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromptRepository extends JpaRepository<PromptEntity, Long> {
}
