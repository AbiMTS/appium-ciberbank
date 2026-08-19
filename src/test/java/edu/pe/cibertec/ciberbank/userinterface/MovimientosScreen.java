package edu.pe.cibertec.ciberbank.userinterface;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MovimientosScreen {

    private MovimientosScreen() {
    }

    public static final Target BOTON_MOVIMIENTOS =
            Target.the("botón Movimientos")
                    .located(By.xpath("//*[@text='Movimientos']"));

    public static final Target CONTADOR_MOVIMIENTOS =
            Target.the("contador de movimientos")
                    .located(By.xpath(
                            "//*[contains(@text,'Mostrando') and contains(@text,'movimientos')]"
                    ));

    public static final Target LISTA_MOVIMIENTOS =
            Target.the("lista de movimientos")
                    .located(By.xpath(
                            "//androidx.recyclerview.widget.RecyclerView"
                    ));

    public static final Target MOVIMIENTO =
            Target.the("movimiento")
                    .located(By.xpath(
                            "//android.widget.TextView[" +
                                    "contains(@text,'Compra') or " +
                                    "contains(@text,'Retiro') or " +
                                    "contains(@text,'Pago') or " +
                                    "contains(@text,'Transferencia')" +
                                    "]"
                    ));

    public static final Target BOTON_FILTRAR =
            Target.the("botón Filtrar")
                    .located(By.xpath("//*[@text='Filtrar']"));

    public static final Target BOTON_LIMPIAR =
            Target.the("botón Limpiar")
                    .located(By.xpath("//*[@text='Limpiar']"));
}
