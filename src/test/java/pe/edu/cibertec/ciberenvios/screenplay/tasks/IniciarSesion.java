package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginUI;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion conCredenciales(String usuario, String clave) {
        return instrumented(IniciarSesion.class, usuario, clave);
    }

    @Override
    @Step("{0} intenta iniciar sesión")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(LoginUI.USUARIO),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(clave).into(LoginUI.CLAVE),
                OcultarTeclado.siEstaVisible(),
                Click.on(LoginUI.INGRESAR)
        );

        if (usuario.isBlank()) {
            actor.attemptsTo(WaitUntil.the(LoginUI.ERROR_USUARIO, isVisible()).forNoMoreThan(10).seconds());
        } else if (clave.isBlank()) {
            actor.attemptsTo(WaitUntil.the(LoginUI.ERROR_CLAVE, isVisible()).forNoMoreThan(10).seconds());
        } else if ("ana".equals(usuario) && "Cibertec123".equals(clave)) {
            actor.attemptsTo(WaitUntil.the(InicioUI.BIENVENIDA, isVisible()).forNoMoreThan(20).seconds());
        } else {
            actor.attemptsTo(WaitUntil.the(LoginUI.ERROR_CREDENCIALES, isVisible()).forNoMoreThan(10).seconds());
        }
    }
}
