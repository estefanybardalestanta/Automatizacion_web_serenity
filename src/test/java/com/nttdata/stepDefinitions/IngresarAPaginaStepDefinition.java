package com.nttdata.stepDefinitions;

import com.nttdata.tasks.NavegarA;
import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;

public class IngresarAPaginaStepDefinition {

    @Given("el {actor} ingresa a la pagina web de Demon Blaze")
    public void elActorIngresaALaPaginaWebDeDemonBlaze(Actor actor) {
//        Abrimos la página web
        actor.attemptsTo(NavegarA.theHomePage());
    }
}


