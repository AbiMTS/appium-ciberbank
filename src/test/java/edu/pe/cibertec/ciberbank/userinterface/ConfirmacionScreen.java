package edu.pe.cibertec.ciberbank.userinterface;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class ConfirmacionScreen {
    private ConfirmacionScreen() {
    }

    public static final Target BOTON_ACEPTAR =
            Target.the("botón Aceptar del diálogo")
                    .located(By.id("android:id/button1"));

    public static final Target BOTON_CANCELAR =
            Target.the("botón Cancelar del diálogo")
                    .located(By.id("android:id/button2"));

    public static final Target TEXTO_CONFIRMACION =
            Target.the("texto de confirmación")
                    .located(By.id("edu.pe.cibertec.ciberbank:id/txt_confirmacion"));

    public static final Target NUMERO_OPERACION =
            Target.the("número de operación")
                    .located(By.id("edu.pe.cibertec.ciberbank:id/txt_numero_operacion"));
}
