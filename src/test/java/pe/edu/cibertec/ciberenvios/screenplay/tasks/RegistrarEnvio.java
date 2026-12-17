package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EnvioQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroUI;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CODIGO_MEMORIA = "codigoConstancia";
    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = Map.copyOf(datos);
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InicioUI.ENVIAR),
                WaitUntil.the(RegistroUI.PASO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistroUI.DESTINO),
                WaitUntil.the(RegistroUI.OPCION_DESTINO(valor("destino")), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroUI.OPCION_DESTINO(valor("destino"))),
                Enter.theValue(valor("peso")).into(RegistroUI.PESO),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroUI.SERVICIO_EXPRES),
                Click.on(RegistroUI.CONTINUAR),
                WaitUntil.the(RegistroUI.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(valor("destinatario")).into(RegistroUI.DESTINATARIO),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(valor("dni")).into(RegistroUI.DNI),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(valor("celular")).into(RegistroUI.CELULAR),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroUI.ENTREGA_DOMICILIO),
                WaitUntil.the(RegistroUI.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(valor("direccion")).into(RegistroUI.DIRECCION),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroUI.CONTINUAR),
                WaitUntil.the(RegistroUI.TOTAL, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(valor("cupon")).into(RegistroUI.CUPON),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroUI.APLICAR_CUPON),
                WaitUntil.the(RegistroUI.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroUI.PAGO_YAPE),
                Click.on(RegistroUI.CONTINUAR),
                WaitUntil.the(RegistroUI.DIALOGO_ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroUI.DIALOGO_ACEPTAR),
                WaitUntil.the(ConstanciaUI.CODIGO, isVisible()).forNoMoreThan(20).seconds()
        );

        String codigo = actor.asksFor(EnvioQuestions.codigoConstancia());
        actor.remember(CODIGO_MEMORIA, codigo);
    }

    private String valor(String clave) {
        String valor = datos.get(clave);
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Falta el dato obligatorio del envío: " + clave);
        }
        return valor;
    }
}
