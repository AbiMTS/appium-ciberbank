package edu.pe.cibertec.ciberbank.tasks;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.core.Serenity;
import net.thucydides.core.webdriver.WebDriverFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class DesplazarLista implements Task {

    private final int cantidad;

    public DesplazarLista(int cantidad) {
        this.cantidad = cantidad;
    }

    public static DesplazarLista veces(int cantidad) {
        return new DesplazarLista(cantidad);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        WebDriverFacade facade =
                (WebDriverFacade) Serenity.getDriver();

        AndroidDriver driver =
                (AndroidDriver) facade.getProxiedDriver();

        for (int i = 0; i < cantidad; i++) {
            int ancho = driver.manage()
                    .window()
                    .getSize()
                    .getWidth();
            int alto = driver.manage()
                    .window()
                    .getSize()
                    .getHeight();
            int x = ancho / 2;
            int inicioY = (int) (alto * 0.75);
            int finalY = (int) (alto * 0.30);
            PointerInput dedo =
                    new PointerInput(
                            PointerInput.Kind.TOUCH,
                            "dedo"
                    );
            Sequence desplazamiento =
                    new Sequence(dedo, 0);
            desplazamiento.addAction(
                    dedo.createPointerMove(
                            Duration.ZERO,
                            PointerInput.Origin.viewport(),
                            x,
                            inicioY
                    )
            );
            desplazamiento.addAction(
                    dedo.createPointerDown(
                            PointerInput.MouseButton.LEFT.asArg()
                    )
            );
            desplazamiento.addAction(
                    dedo.createPointerMove(
                            Duration.ofMillis(700),
                            PointerInput.Origin.viewport(),
                            x,
                            finalY
                    )
            );
            desplazamiento.addAction(
                    dedo.createPointerUp(
                            PointerInput.MouseButton.LEFT.asArg()
                    )
            );
            driver.perform(
                    Collections.singletonList(desplazamiento)
            );
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
