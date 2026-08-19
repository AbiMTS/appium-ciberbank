package edu.pe.cibertec.ciberbank.userinterface;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
public class PerfilScreen {
    private PerfilScreen() {
    }

    public static final Target BOTON_MENU =
            Target.the("botón menú")
                    .located(By.id(
                            "edu.pe.cibertec.ciberbank:id/btn_menu"
                    ));

    public static final Target OPCION_PERFIL =
            Target.the("opción Perfil")
                    .located(By.xpath("//*[@text='Perfil']"));

    public static final Target BOTON_CERRAR_SESION =
            Target.the("botón cerrar sesión")
                    .located(By.xpath(
                            "//*[contains(@text,'Cerrar sesión') or " +
                                    "contains(@text,'Cerrar Sesión')]"
                    ));
    public static final Target BOTON_ATRAS =
            Target.the("botón atrás")
                    .located(By.xpath(
                            "//*[@content-desc='Navigate up' or " +
                                    "@content-desc='Back']"
                    ));
    public static final Target CAMPO_USUARIO_LOGIN =
            Target.the("campo usuario de login")
                    .located(By.id(
                            "edu.pe.cibertec.ciberbank:id/inp_usuario"
                    ));
}
