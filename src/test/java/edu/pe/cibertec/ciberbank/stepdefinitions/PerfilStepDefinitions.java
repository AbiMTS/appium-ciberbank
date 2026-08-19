package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.userinterface.DasboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.PerfilScreen;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class PerfilStepDefinitions {

    private static final Target CAMPO_USUARIO_LOGIN =
            Target.the("campo usuario de login")
                    .located(By.id(
                            "edu.pe.cibertec.ciberbank:id/inp_usuario"
                    ));

    @Cuando("presiona el botón atrás")
    public void presiona_el_boton_atras() {

        theActorInTheSpotlight().attemptsTo(
                Click.on(PerfilScreen.BOTON_ATRAS)
        );
    }

    @Cuando("abre el menú de usuario")
    public void abre_el_menu_de_usuario() {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(
                        DasboardScreen.BOTON_MENU,
                        isVisible()
                ).forNoMoreThan(20).seconds(),

                Click.on(DasboardScreen.BOTON_MENU)
        );
    }

    @Cuando("selecciona cerrar sesión")
    public void selecciona_cerrar_sesion() {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(
                        PerfilScreen.BOTON_CERRAR_SESION,
                        isVisible()
                ).forNoMoreThan(20).seconds(),

                Click.on(PerfilScreen.BOTON_CERRAR_SESION)
        );
    }

    @Entonces("debería regresar a la pantalla de login")
    public void deberia_regresar_a_la_pantalla_de_login() {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(
                        CAMPO_USUARIO_LOGIN,
                        isVisible()
                ).forNoMoreThan(20).seconds()
        );

        Ensure.that(
                CAMPO_USUARIO_LOGIN
        ).isEnabled();
    }
}
