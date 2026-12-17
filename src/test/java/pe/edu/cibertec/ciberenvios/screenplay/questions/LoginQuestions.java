package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginUI;

public class LoginQuestions {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> mensajeError() {
        return actor -> {
            if (LoginUI.ERROR_USUARIO.resolveFor(actor).isVisible()) {
                return LoginUI.ERROR_USUARIO.resolveFor(actor).getText();
            }
            if (LoginUI.ERROR_CLAVE.resolveFor(actor).isVisible()) {
                return LoginUI.ERROR_CLAVE.resolveFor(actor).getText();
            }
            return LoginUI.ERROR_CREDENCIALES.resolveFor(actor).getText();
        };
    }

    public static Question<Boolean> sigueEnLogin() {
        return actor -> LoginPage.TITULO.resolveFor(actor).isVisible();
    }
}
