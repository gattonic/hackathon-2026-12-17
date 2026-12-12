package de.adesso.hackathon.quiz;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

/**
 * Erzwingt die Schichtenarchitektur des Backends:
 * <ul>
 *   <li>Controller greifen nur auf Services zu.</li>
 *   <li>Services greifen auf Repositories zu.</li>
 *   <li>Repositories werden nur von Services verwendet.</li>
 *   <li>Entities verlassen die Service-Schicht nicht; Controller arbeiten mit DTOs.</li>
 * </ul>
 */
@AnalyzeClasses(packages = "de.adesso.hackathon.quiz", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

	private static final String CONTROLLER = "de.adesso.hackathon.quiz.controller..";
	private static final String SERVICE = "de.adesso.hackathon.quiz.service..";
	private static final String REPOSITORY = "de.adesso.hackathon.quiz.repository..";
	private static final String ENTITY = "de.adesso.hackathon.quiz.entity..";

	@ArchTest
	static final ArchRule schichtenWerdenEingehalten = layeredArchitecture()
			.consideringOnlyDependenciesInLayers()
			.layer("Controller").definedBy(CONTROLLER)
			.layer("Service").definedBy(SERVICE)
			.layer("Repository").definedBy(REPOSITORY)
			.whereLayer("Controller").mayNotBeAccessedByAnyLayer()
			.whereLayer("Service").mayOnlyBeAccessedByLayers("Controller")
			.whereLayer("Repository").mayOnlyBeAccessedByLayers("Service");

	@ArchTest
	static final ArchRule controllerVerwendenKeineEntities = noClasses()
			.that().resideInAPackage(CONTROLLER)
			.should().dependOnClassesThat().resideInAPackage(ENTITY);

	@ArchTest
	static final ArchRule controllerLiegenImControllerPaket = classes()
			.that().areAnnotatedWith(RestController.class)
			.should().resideInAPackage(CONTROLLER);

	@ArchTest
	static final ArchRule servicesLiegenImServicePaket = classes()
			.that().areAnnotatedWith(Service.class)
			.should().resideInAPackage(SERVICE);

	@ArchTest
	static final ArchRule repositoriesLiegenImRepositoryPaket = classes()
			.that().areAssignableTo(Repository.class)
			.should().resideInAPackage(REPOSITORY);
}
