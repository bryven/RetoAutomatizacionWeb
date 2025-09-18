package com.co.reto.stepsdefinitions;

import com.co.reto.enums.Credenciales;
import com.co.reto.enums.DatosCompra;
import com.co.reto.enums.MensajesEsperados;
import com.co.reto.questions.MensajeConfirmacion;
import com.co.reto.tasks.AgregarProductos;
import com.co.reto.tasks.FinalizarCompra;
import com.co.reto.tasks.IniciarSesion;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class ComprarProductoStepDefinitions {

    @Dado("el usuario inicia sesion en la pagina")
    public void elUsuarioIniciaSesionEnLaPagina() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(
                        Credenciales.USUARIO.getValor(),
                        Credenciales.CONTRASENA.getValor()
                )
        );
    }

    @Cuando("compra un producto")
    public void compraUnProducto() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarProductos.alCarrito()
        );
        OnStage.theActorInTheSpotlight().attemptsTo(
                FinalizarCompra.conDatos(
                        DatosCompra.NOMBRE.getValor(),
                        DatosCompra.APELLIDO.getValor(),
                        DatosCompra.CODIGO_POSTAL.getValor()
                )
        );
    }

    @Entonces("se muestra el mensaje de confirmacion de la orden")
    public void seMuestraElMensajeDeConfirmacionDeLaOrden() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(MensajeConfirmacion.es(),
                        equalTo(MensajesEsperados.ORDEN_EXITOSA.getValor()))
        );
    }
}
