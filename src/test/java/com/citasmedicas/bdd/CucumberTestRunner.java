package com.citasmedicas.bdd;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

/**
 * Runner de los 5 Feature files (HU-01 a HU-05) ubicados en
 * src/test/resources/features, usando Cucumber sobre JUnit Platform.
 *
 * Ejecutar con: mvn test  (se incluye automáticamente vía Surefire + JUnit Platform)
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.citasmedicas.bdd.steps")
public class CucumberTestRunner {
}
