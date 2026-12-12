package de.adesso.hackathon.quiz.repository;

import de.adesso.hackathon.quiz.entity.Spruch;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SpruchRepository extends JpaRepository<Spruch, Long> {

	@Query(value = "SELECT * FROM spruch ORDER BY RAND() LIMIT 1", nativeQuery = true)
	Optional<Spruch> findRandom();
}
