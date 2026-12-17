package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EnvioQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("anula el envío")
    public void anulaElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.confirmando());
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(IntentarAnularEnvio.paraElDetalleActual());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.mensajeAnulacion()).isEqualTo(mensaje)
        );
    }

    @Then("el estado debería seguir como {string}")
    public void elEstadoDeberiaSeguirComo(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.estado()).isEqualTo(estado)
        );
    }
}
