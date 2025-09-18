package com.co.reto.runners;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features/comprar_producto_e2e.feature",
    glue = "com.co.reto.stepsdefinitions",
    snippets = SnippetType.CAMELCASE,
    dryRun = false
)
public class CompraRunner {

}
