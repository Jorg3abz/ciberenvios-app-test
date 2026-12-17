package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroUI {

    private static final String SCROLLABLE_ID =
            "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(";

    public static final Target PASO = Target.the("indicador del paso de registro")
            .located(AppiumBy.id("lbl_paso"));
    public static final Target DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));
    public static Target OPCION_DESTINO(String destino) {
        return Target.the("destino " + destino)
                .located(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + destino + "\")"));
    }
    public static final Target PESO = Target.the("campo del peso")
            .located(AppiumBy.id("inp_peso"));
    public static final Target SERVICIO_EXPRES = Target.the("servicio exprés")
            .located(AppiumBy.id("opc_expres"));
    public static final Target DESTINATARIO = Target.the("campo del destinatario")
            .located(AppiumBy.id("inp_destinatario"));
    public static final Target DNI = Target.the("campo del DNI")
            .located(AppiumBy.id("inp_dni"));
    public static final Target CELULAR = Target.the("campo del celular")
            .located(AppiumBy.id("inp_celular"));
    public static final Target ENTREGA_DOMICILIO = Target.the("entrega a domicilio")
            .located(AppiumBy.androidUIAutomator(SCROLLABLE_ID
                    + "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/opc_domicilio\"))"));
    public static final Target DIRECCION = Target.the("campo de la dirección")
            .located(AppiumBy.id("inp_direccion"));
    public static final Target CUPON = Target.the("campo del cupón")
            .located(AppiumBy.androidUIAutomator(SCROLLABLE_ID
                    + "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/inp_cupon\"))"));
    public static final Target APLICAR_CUPON = Target.the("botón Aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));
    public static final Target CUPON_APLICADO = Target.the("confirmación de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));
    public static final Target PAGO_YAPE = Target.the("método de pago Yape")
            .located(AppiumBy.androidUIAutomator(SCROLLABLE_ID
                    + "new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/opc_yape\"))"));
    public static final Target CONTINUAR = Target.the("botón para continuar el registro")
            .located(AppiumBy.id("btn_continuar"));
    public static final Target TOTAL = Target.the("total del envío")
            .located(AppiumBy.id("lbl_resumen_total"));
    public static final Target DIALOGO_ACEPTAR = Target.the("botón Aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));
}
