package de.adesso.hackathon.quiz.service;

import de.adesso.hackathon.quiz.dto.SpruchDto;
import de.adesso.hackathon.quiz.exception.SpruchNotFoundException;
import de.adesso.hackathon.quiz.repository.SpruchRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SpruchService {

	private final SpruchRepository spruchRepository;

	@Transactional(readOnly = true)
	public SpruchDto getZufaelligenSpruch() {
		return spruchRepository.findRandom()
				.map(s -> new SpruchDto(s.getId(), s.getSpruch()))
				.orElseThrow(() -> new SpruchNotFoundException("Keine Sprüche vorhanden"));
	}
}
