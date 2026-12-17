package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleUI;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio confirmando() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    @Step("{0} anula el envío y confirma el diálogo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DetalleUI.ANULAR),
                WaitUntil.the(DetalleUI.DIALOGO_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetalleUI.DIALOGO_ACEPTAR),
                WaitUntil.the(DetalleUI.ESTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}
