package edu.pe.cibertec.ciberbank.tasks;

import edu.pe.cibertec.ciberbank.userinterface.DashboardScreen;
import edu.pe.cibertec.ciberbank.userinterface.LoginScreen;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
/** Completa el formulario de login y pulsa Ingresar. */

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion con(String usuario, String clave) {
        return new IniciarSesion(usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                // Esperar a que aparezca la pantalla de Login
                WaitUntil.the(LoginScreen.CAMPO_USUARIO, isVisible())
                        .forNoMoreThan(30)
                        .seconds(),

                // Ingresar usuario
                Enter.theValue(usuario)
                        .into(LoginScreen.CAMPO_USUARIO),

                // Ingresar contraseña
                Enter.theValue(clave)
                        .into(LoginScreen.CAMPO_CLAVE),

                // Cerrar teclado
                OcultarTeclado.siEstaAbierto(),

                // Esperar a que aparezca el botón
                WaitUntil.the(LoginScreen.BOTON_INGRESAR, isVisible())
                        .forNoMoreThan(30)
                        .seconds(),

                // Pulsar Ingresar
                Click.on(LoginScreen.BOTON_INGRESAR),
                WaitUntil.the(DashboardScreen.SALUDO, isVisible())
                        .forNoMoreThan(30)
                        .seconds()
        );

    }
}
