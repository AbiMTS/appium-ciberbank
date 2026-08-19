package edu.pe.cibertec.ciberbank.tasks;
import edu.pe.cibertec.ciberbank.userinterface.ConfirmacionScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
public class ConfirmarTransferencia implements Task{

    public static ConfirmarTransferencia ahora() {
        return new ConfirmarTransferencia();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ConfirmacionScreen.BOTON_ACEPTAR)
        );
    }
}
