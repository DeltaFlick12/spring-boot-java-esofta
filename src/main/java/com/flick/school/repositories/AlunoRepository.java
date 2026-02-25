package com.flick.school.repositories;

import com.flick.school.models.AlunoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository  extends JpaRepository<AlunoModel, Long> {
}
