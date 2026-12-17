package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioUI;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvioRecibido implements Task {

    public static RastrearEnvioRecibido conCodigoRecibido() {
        return instrumented(RastrearEnvioRecibido.class);
    }

    @Override
    @Step("{0} vuelve al inicio y rastrea el código recibido")
    public <T extends Actor> void performAs(T actor) {
        String codigo = actor.recall(RegistrarEnvio.CODIGO_MEMORIA);
        actor.attemptsTo(
                Click.on(ConstanciaUI.IR_A_INICIO),
                WaitUntil.the(InicioUI.BIENVENIDA, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(codigo).into(InicioUI.CODIGO_RASTREO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioUI.RASTREAR),
                WaitUntil.the(DetalleUI.ESTADO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
