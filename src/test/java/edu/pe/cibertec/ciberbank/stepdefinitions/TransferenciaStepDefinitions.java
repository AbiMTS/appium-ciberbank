package edu.pe.cibertec.ciberbank.stepdefinitions;


import edu.pe.cibertec.ciberbank.questions.TextoDe;
import edu.pe.cibertec.ciberbank.tasks.EsperarLaPantallaDeLogin;
import edu.pe.cibertec.ciberbank.tasks.IniciarSesion;
import edu.pe.cibertec.ciberbank.tasks.IrATransferencias;
import edu.pe.cibertec.ciberbank.tasks.RealizarTransferencia;
import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.ensure.Ensure;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class TransferenciaStepDefinitions {

    @Dado("que {word} está en la pantalla de transferencia")
    public void que_esta_en_la_pantalla_de_transferencia(String actor) {
        theActorCalled(actor).attemptsTo(
                EsperarLaPantallaDeLogin.queSeMuestre(),
                IniciarSesion.con("jaime", "Cibertec123"),
                IrATransferencias.ahora()
        );
    }

    @Cuando("realiza una transferencia de {string} al destinatario {string}")
    public void realiza_una_transferencia_de_al_destinatario(String monto, String destinatario) {
        theActorInTheSpotlight().attemptsTo(
                RealizarTransferencia.con(destinatario, monto)
        );
    }

    @Entonces("debería ver el mensaje de error de monto {string}")
    public void deberia_ver_el_mensaje_de_error_de_monto(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(
                        TextoDe.el(TransferenciaScreen.ERROR_MONTO)
                                .answeredBy(theActorInTheSpotlight())
                ).isEqualTo(mensaje)
        );
    }
}
