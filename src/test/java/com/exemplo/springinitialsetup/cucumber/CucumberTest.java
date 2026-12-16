package com.exemplo.springinitialsetup.cucumber;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

/**
 * Ponto de entrada dos testes Cucumber.
 * Roda todos os arquivos .feature de src/test/resources/features
 * usando os steps do pacote com.exemplo.springinitialsetup.cucumber.
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.exemplo.springinitialsetup.cucumber")
class CucumberTest {
}
