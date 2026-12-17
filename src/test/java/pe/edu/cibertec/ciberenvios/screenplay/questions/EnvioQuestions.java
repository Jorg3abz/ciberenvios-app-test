package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleUI;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioUI;

public class EnvioQuestions {

    public static Question<String> saludo() {
        return Text.of(InicioUI.BIENVENIDA).describedAs("el saludo de inicio");
    }

    public static Question<String> codigoConstancia() {
        return Text.of(ConstanciaUI.CODIGO).describedAs("el código de la constancia");
    }

    public static Question<String> montoConstancia() {
        return Text.of(ConstanciaUI.MONTO).describedAs("el monto de la constancia");
    }

    public static Question<String> estado() {
        return Text.of(DetalleUI.ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigoDetalle() {
        return Text.of(DetalleUI.CODIGO).describedAs("el código del detalle");
    }

    public static Question<String> mensajeAnulacion() {
        return Text.of(DetalleUI.ERROR_ANULACION).describedAs("el mensaje de anulación");
    }

    public static Question<Boolean> mapaVisible() {
        return actor -> DetalleUI.MAPA.resolveFor(actor).isVisible();
    }
}
