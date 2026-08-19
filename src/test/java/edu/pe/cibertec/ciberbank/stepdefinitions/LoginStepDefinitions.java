package edu.pe.cibertec.ciberbank.stepdefinitions;

import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.is;
import net.serenitybdd.screenplay.ensure.Ensure;

public class LoginStepDefinitions {

    @Before
    public void preparaEscenario() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Jaime");
    }

    @After
    public void cierraEscenario() {
        OnStage.drawTheCurtain();
    }

    @Dado("que {word} está en la pantalla de login")
    public void que_esta_en_la_pantalla_de_login(String actor) {
        theActorInTheSpotlight().attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre()
        );
    }

    @Cuando("ingresa el usuario {string} y la contraseña {string}")
    public void ingresa_el_usuario_y_la_contrasena(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.con(usuario, clave)
        );
    }

    @Entonces("debería ver el saludo {string}")
    public void deberia_ver_el_saludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DashboardScreen.SALUDO, isVisible())
                        .forNoMoreThan(30).seconds(),

                Ensure.that(
                        TextoDe.el(DashboardScreen.SALUDO)
                                .answeredBy(theActorInTheSpotlight())
                ).isEqualTo(saludo)
        );
    }

    @Y("el saldo mostrado debería ser {string}")
    public void el_saldo_mostrado_deberia_ser(String saldo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TextoDe.el(DashboardScreen.SALDO_PRINCIPAL)
                                .answeredBy(theActorInTheSpotlight())
                ).isEqualTo(saldo)
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberia_ver_el_mensaje_de_error(String mensaje) {
        if (mensaje.equals("El usuario es obligatorio")) {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(
                            TextoDe.el(LoginScreen.ERROR_USUARIO)
                                    .answeredBy(theActorInTheSpotlight())
                    ).isEqualTo(mensaje)
            );

        } else {

            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(
                            TextoDe.el(LoginScreen.ERROR_LOGIN)
                                    .answeredBy(theActorInTheSpotlight())
                    ).isEqualTo(mensaje)
            );
        }
    }
}
