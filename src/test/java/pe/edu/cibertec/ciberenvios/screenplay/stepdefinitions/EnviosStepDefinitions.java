package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EnvioQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvioRecibido;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void anaIngresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales("ana", "Cibertec123")
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(DataTable tabla) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(tabla.asMap(String.class, String.class))
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstancia(String monto) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.montoConstancia()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        theActorInTheSpotlight().attemptsTo(RastrearEnvioRecibido.conCodigoRecibido());
    }

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        Actor actor = theActorInTheSpotlight();
        String codigoEsperado = actor.recall(RegistrarEnvio.CODIGO_MEMORIA);
        actor.attemptsTo(
                Ensure.that(EnvioQuestions.codigoDetalle()).isEqualTo(codigoEsperado)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.mapaVisible()).isEqualTo(true)
        );
    }
}
