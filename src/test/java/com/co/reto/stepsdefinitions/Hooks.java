package com.co.reto.stepsdefinitions;


import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

public class Hooks {

  private EnvironmentVariables environmentVariable;


  @Managed
  WebDriver Navegador;

  @Before
  public void SetUp() {
    WebDriverManager.chromedriver().clearDriverCache().setup();
    OnStage.setTheStage(Cast.ofStandardActors());
    OnStage.theActorCalled("User");
    OnStage.theActorInTheSpotlight().can(BrowseTheWeb.with(Navegador));

    String WebServiceEndpoint = EnvironmentSpecificConfiguration.from(environmentVariable)
        .getProperty("environments.default.webdriver.base.url");
    String URL = WebServiceEndpoint.toString();
    OnStage.theActorInTheSpotlight().wasAbleTo(Open.url(URL));
  }
}
