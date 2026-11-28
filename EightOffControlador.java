package eightoff.practica4_alg20262.Controlador;

import eightoff.practica4_alg20262.Modelo.JuegoEightOff;
import eightoff.practica4_alg20262.Modelo.Lugar;
import eightoff.practica4_alg20262.Modelo.Movimiento;
import eightoff.practica4_alg20262.Vista.EightOffFX;

import javafx.application.Application;
import javafx.stage.Stage;

public class EightOffControlador extends Application {

    private JuegoEightOff modelo;
    private EightOffFX vista;

    private Lugar origenSeleccionado = null;
    private int indiceSeleccionado = -1;

    @Override
    public void start(Stage stage) {
        modelo = new JuegoEightOff();
        vista = new EightOffFX();

        conectarEventos();
        vista.actualizarPantalla(modelo);

        stage.setTitle("Eight Off");
        stage.setScene(vista.getEscena());
        stage.show();
    }

    private void conectarEventos() {
        for (int i = 0; i < 8; i++) {
            int columna = i;
            vista.getZonaColumna(i).setOnMouseClicked(evento -> clicEnColumna(columna));
        }
        for (int i = 0; i < 8; i++) {
            int celda = i;
            vista.getZonaCelda(i).setOnMouseClicked(evento -> clicEnCelda(celda));
        }
        for (int i = 0; i < 4; i++) {
            vista.getZonaFundacion(i).setOnMouseClicked(evento -> clicEnFundacion());
        }

        vista.getPistaBtn().setOnAction(evento -> pedirPista());
        vista.getDeshacerBtn().setOnAction(evento -> deshacer());
        vista.getNuevoBtn().setOnAction(evento -> nuevoJuego());
    }

    private void clicEnColumna(int columna) {
        if (origenSeleccionado == null) {
            seleccionar(Lugar.COLUMNA, columna);
        } else if (origenSeleccionado == Lugar.COLUMNA && indiceSeleccionado == columna) {
            cancelarSeleccion();
        } else {
            boolean seMovio = modelo.moverAColumna(origenSeleccionado, indiceSeleccionado, columna);
            terminarIntento(seMovio);
        }
    }

    private void clicEnCelda(int celda) {
        if (origenSeleccionado == null) {
            seleccionar(Lugar.CELDA, celda);
        } else if (origenSeleccionado == Lugar.CELDA && indiceSeleccionado == celda) {
            cancelarSeleccion();
        } else if (origenSeleccionado == Lugar.COLUMNA) {
            boolean seMovio = modelo.moverColumnaACelda(indiceSeleccionado, celda);
            terminarIntento(seMovio);
        } else {
            terminarIntento(false);
        }
    }

    private void clicEnFundacion() {
        if (origenSeleccionado == null) {
            vista.mostrarMensaje("Primero selecciona la carta que quieres mover");
        } else {
            boolean seMovio = modelo.moverAFundacion(origenSeleccionado, indiceSeleccionado);
            terminarIntento(seMovio);
        }
    }

    private void pedirPista() {
        Movimiento pista = modelo.darPista();
        quitarSeleccion();
        if (pista == null) {
            vista.mostrarMensaje("No hay movimientos posibles");
        } else {
            vista.marcarCarta(pista.getOrigen(), pista.getIndiceOrigen(), true);
            vista.mostrarMensaje(vista.describirPista(pista));
        }
        vista.actualizarPantalla(modelo);
    }

    private void deshacer() {
        quitarSeleccion();
        boolean seDeshizo = modelo.deshacerMovimiento();
        if (seDeshizo) {
            vista.mostrarMensaje("Movimiento deshecho");
        } else {
            vista.mostrarMensaje("No hay movimientos para deshacer");
        }
        vista.actualizarPantalla(modelo);
    }

    private void nuevoJuego() {
        quitarSeleccion();
        modelo.iniciarNuevoJuego();
        vista.mostrarMensaje("");
        vista.actualizarPantalla(modelo);
    }

    private void seleccionar(Lugar lugar, int indice) {
        if (modelo.isTerminado() || modelo.verCarta(lugar, indice) == null) {
            return;
        }
        origenSeleccionado = lugar;
        indiceSeleccionado = indice;
        vista.marcarCarta(lugar, indice, false);
        vista.mostrarMensaje("Ahora elige a dónde moverla");
        vista.actualizarPantalla(modelo);
    }

    private void cancelarSeleccion() {
        quitarSeleccion();
        vista.mostrarMensaje("");
        vista.actualizarPantalla(modelo);
    }

    private void quitarSeleccion() {
        origenSeleccionado = null;
        indiceSeleccionado = -1;
        vista.quitarMarca();
    }

    private void terminarIntento(boolean seMovio) {
        quitarSeleccion();
        if (seMovio) {
            vista.mostrarMensaje("");
        } else {
            vista.mostrarMensaje("Ese movimiento no es válido");
        }
        vista.actualizarPantalla(modelo);

        if (seMovio) {
            revisarFinDelJuego();
        }
    }

    private void revisarFinDelJuego() {
        if (modelo.isGanado()) {
            vista.mostrarAviso("Eight Off", "¡Felicidades, has ganado!");
        } else if (modelo.isTerminado()) {
            vista.mostrarAviso("Eight Off", "Ya no hay más movimientos posibles. El juego terminó.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}