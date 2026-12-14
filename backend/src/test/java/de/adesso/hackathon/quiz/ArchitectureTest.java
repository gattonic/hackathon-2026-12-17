package de.adesso.hackathon.quiz;

import static com.tngtech.archunit.library.GeneralCodingRules.NO_CLASSES_SHOULD_ACCESS_STANDARD_STREAMS;
import static com.tngtech.archunit.library.GeneralCodingRules.NO_CLASSES_SHOULD_USE_FIELD_INJECTION;
import static com.tngtech.archunit.library.GeneralCodingRules.NO_CLASSES_SHOULD_USE_JAVA_UTIL_LOGGING;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

/**
 * Allgemeine Regeln, unabhängig von der gewählten Architektur.
 * Eigene Architekturregeln (aus euren ADRs) gehören hier dazu.
 */
@AnalyzeClasses(packages = "de.adesso.hackathon.quiz", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

	/** Pakete unterhalb von de.adesso.hackathon.quiz dürfen sich nicht gegenseitig zyklisch verwenden. */
	@ArchTest
	static final ArchRule keineZyklenZwischenPaketen = slices()
			.matching("de.adesso.hackathon.quiz.(*)..")
			.should().beFreeOfCycles()
			.allowEmptyShould(true);

	/** Abhängigkeiten per Konstruktor, nicht per @Autowired auf Feldern. */
	@ArchTest
	static final ArchRule keineFieldInjection = NO_CLASSES_SHOULD_USE_FIELD_INJECTION;

	/** Kein System.out / System.err – Logging über SLF4J. */
	@ArchTest
	static final ArchRule keinSystemOut = NO_CLASSES_SHOULD_ACCESS_STANDARD_STREAMS;

	/** Kein java.util.logging – Logging über SLF4J. */
	@ArchTest
	static final ArchRule keinJavaUtilLogging = NO_CLASSES_SHOULD_USE_JAVA_UTIL_LOGGING;
}
