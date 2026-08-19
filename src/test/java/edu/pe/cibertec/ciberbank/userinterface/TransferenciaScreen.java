package edu.pe.cibertec.ciberbank.userinterface;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class TransferenciaScreen {
    private static final String PAQUETE = "edu.pe.cibertec.ciberbank:id/";

    private TransferenciaScreen() {
    }

    public static final Target SPINNER_BENEFICIARIO =
            Target.the("spinner de beneficiario")
                    .located(By.id(PAQUETE + "spn_beneficiario"));

    public static final Target CAMPO_MONTO =
            Target.the("campo monto")
                    .located(By.id(PAQUETE + "inp_monto"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón Continuar")
                    .located(By.id(PAQUETE + "btn_continuar"));

    public static final Target CUENTA_DESTINO =
            Target.the("cuenta destino")
                    .located(By.id(PAQUETE + "lbl_cuenta_destino"));

    public static final Target SALDO_DISPONIBLE =
            Target.the("saldo disponible")
                    .located(By.id(PAQUETE + "lbl_saldo_disponible"));
    public static final Target ERROR_MONTO =
            Target.the("mensaje de error de monto")
                    .located(By.id(PAQUETE + "err_transferencia"));

}
