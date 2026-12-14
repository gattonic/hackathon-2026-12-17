package de.adesso.hackathon.quiz.spruch;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/sprueche")
@RequiredArgsConstructor
public class SpruchController {

	private final SpruchRepository spruchRepository;

	@GetMapping
	public SpruchDto getSpruch() {
		return spruchRepository.findRandom()
				.map(s -> new SpruchDto(s.getId(), s.getSpruch()))
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Keine Sprüche vorhanden"));
	}
}
