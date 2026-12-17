package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EnvioQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.questions.LoginQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinitions {

    @When("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.conCredenciales(usuario, clave));
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.saludo()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensajeDeLogin(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginQuestions.mensajeError()).isEqualTo(mensaje)
        );
    }

    @Then("la app debería seguir en el login")
    public void deberiaSeguirEnElLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LoginQuestions.sigueEnLogin()).isEqualTo(true)
        );
    }
}
