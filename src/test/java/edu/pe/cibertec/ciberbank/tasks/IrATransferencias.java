package edu.pe.cibertec.ciberbank.tasks;
import edu.pe.cibertec.ciberbank.userinterface.DasboardScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import io.cucumber.java.es.Dado;
public class IrATransferencias  implements Task{
    public static IrATransferencias ahora() {
        return new IrATransferencias();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DasboardScreen.BOTON_TRANSFERIR)
        );
    }

}
