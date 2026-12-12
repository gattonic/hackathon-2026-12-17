package de.adesso.hackathon.quiz.controller;

import de.adesso.hackathon.quiz.dto.SpruchDto;
import de.adesso.hackathon.quiz.service.SpruchService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/sprueche")
@RequiredArgsConstructor
public class SpruchController {

	private final SpruchService spruchService;

	@GetMapping
	public SpruchDto getSpruch() {
		return spruchService.getZufaelligenSpruch();
	}
}
