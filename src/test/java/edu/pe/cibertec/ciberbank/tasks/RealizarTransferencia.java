package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.TransferenciaScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RealizarTransferencia implements Task {
    private final String beneficiario;
    private final String monto;

    public RealizarTransferencia(String beneficiario, String monto) {
        this.beneficiario = beneficiario;
        this.monto = monto;
    }

    public static RealizarTransferencia con(String beneficiario, String monto) {
        return new RealizarTransferencia(beneficiario, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(TransferenciaScreen.SPINNER_BENEFICIARIO),

                Click.on(
                        Target.the("beneficiario " + beneficiario)
                                .located(By.xpath(
                                        "//*[@text='" + beneficiario + "' or starts-with(@text,'" + beneficiario + "')]"
                                ))
                ),

                Enter.theValue(monto)
                        .into(TransferenciaScreen.CAMPO_MONTO),

                Click.on(TransferenciaScreen.BOTON_CONTINUAR)
        );
    }
}
