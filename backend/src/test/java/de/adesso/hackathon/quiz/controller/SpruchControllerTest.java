package de.adesso.hackathon.quiz.controller;

import static org.assertj.core.api.Assertions.assertThat;

import de.adesso.hackathon.quiz.dto.SpruchDto;
import de.adesso.hackathon.quiz.repository.SpruchRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpruchControllerTest {

	@Autowired
	private SpruchController spruchController;

	@Autowired
	private SpruchRepository spruchRepository;

	@Test
	void datenbankEnthaeltZehnSprueche() {
		assertThat(spruchRepository.count()).isEqualTo(10);
	}

	@Test
	void liefertEinenSpruch() {
		SpruchDto dto = spruchController.getSpruch();
		assertThat(dto.id()).isNotNull();
		assertThat(dto.spruch()).isNotBlank();
	}
}
