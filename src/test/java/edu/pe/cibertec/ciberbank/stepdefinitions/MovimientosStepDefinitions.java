package edu.pe.cibertec.ciberbank.stepdefinitions;
import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.DesplazarLista;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.DasboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import edu.pe.cibertec.ciberbank.userinterface.MovimientosScreen;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class MovimientosStepDefinitions {

    private static final Target OPCION_MOVIMIENTOS =
            Target.the("opción Movimientos del menú")
                    .located(By.xpath("//*[@text='Movimientos']"));

    @Dado("que Jaime está en la pantalla de movimientos")
    public void que_jaime_esta_en_la_pantalla_de_movimientos() {

        theActorInTheSpotlight().attemptsTo(

                // Iniciar sesión porque noReset=false
                IniciarSesion.con("jaime", "Cibertec123"),

                // Esperar Dashboard
                WaitUntil.the(
                        DasboardScreen.BOTON_MENU,
                        isVisible()
                ).forNoMoreThan(30).seconds(),

                // Abrir menú
                Click.on(DasboardScreen.BOTON_MENU),

                // Seleccionar Movimientos
                WaitUntil.the(
                        OPCION_MOVIMIENTOS,
                        isVisible()
                ).forNoMoreThan(30).seconds(),

                Click.on(OPCION_MOVIMIENTOS),

                // Esperar pantalla de movimientos
                WaitUntil.the(
                        MovimientosScreen.CONTADOR_MOVIMIENTOS,
                        isVisible()
                ).forNoMoreThan(30).seconds()
        );
    }

    @Cuando("desplaza la lista de movimientos")
    public void desplaza_la_lista_de_movimientos() {

        theActorInTheSpotlight().attemptsTo(
                DesplazarLista.veces(3)
        );
    }

    @Entonces("debería visualizar el contador de movimientos")
    public void deberia_visualizar_el_contador_de_movimientos() {

        theActorInTheSpotlight().attemptsTo(

                WaitUntil.the(
                        MovimientosScreen.CONTADOR_MOVIMIENTOS,
                        isVisible()
                ).forNoMoreThan(30).seconds(),

                Ensure.that(
                        TextoDe.el(
                                MovimientosScreen.CONTADOR_MOVIMIENTOS
                        ).answeredBy(
                                theActorInTheSpotlight()
                        )
                ).contains("movimientos")
        );
    }
}
