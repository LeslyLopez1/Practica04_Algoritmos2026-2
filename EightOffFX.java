package eightoff.practica4_alg20262.Vista;

import eightoff.practica4_alg20262.Modelo.DeckOfCards.CartaInglesa;
import eightoff.practica4_alg20262.Modelo.JuegoEightOff;
import eightoff.practica4_alg20262.Modelo.Listas.ListaSimple;
import eightoff.practica4_alg20262.Modelo.Lugar;
import eightoff.practica4_alg20262.Modelo.Movimiento;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.util.HashMap;

public class EightOffFX {

    private int anchoCarta = 70;
    private int altoCarta = 101;
    private int separacion = 12;
    private int margenX = 20;
    private int filaArribaY = 20;
    private int tableroY = 146;
    private int fundacionesX = 740;

    private Pane[] zonasColumnas;
    private Pane[] zonasCeldas;
    private Pane[] zonasFundaciones;

    private Label mensajeLabel;
    private Label movimientosLabel;
    private Button pistaBtn;
    private Button deshacerBtn;
    private Button nuevoBtn;

    private Lugar marcaLugar = null;
    private int marcaIndice = -1;
    private Color marcaColor = Color.YELLOW;

    private HashMap<String, Image> imagenes = new HashMap<>();

    private Scene escena;

    public EightOffFX() {
        construirPantalla();
    }

    private void construirPantalla() {
        Pane mesa = new Pane();
        mesa.setStyle("-fx-background-color: #0b6623;"); // verde de mesa


        zonasCeldas = new Pane[8];
        for (int i = 0; i < 8; i++) {
            zonasCeldas[i] = crearZona(altoCarta);
            zonasCeldas[i].setLayoutX(margenX + i * (anchoCarta + separacion));
            zonasCeldas[i].setLayoutY(filaArribaY);
            mesa.getChildren().add(zonasCeldas[i]);
        }

        zonasFundaciones = new Pane[4];
        for (int i = 0; i < 4; i++) {
            zonasFundaciones[i] = crearZona(altoCarta);
            zonasFundaciones[i].setLayoutX(fundacionesX);
            zonasFundaciones[i].setLayoutY(filaArribaY + i * (altoCarta + separacion));
            mesa.getChildren().add(zonasFundaciones[i]);
        }

        zonasColumnas = new Pane[8];
        for (int i = 0; i < 8; i++) {
            zonasColumnas[i] = crearZona(480);
            zonasColumnas[i].setLayoutX(margenX + i * (anchoCarta + separacion));
            zonasColumnas[i].setLayoutY(tableroY);
            mesa.getChildren().add(zonasColumnas[i]);
        }

        mensajeLabel = new Label();
        mensajeLabel.setStyle("-fx-text-fill: yellow; -fx-font-size: 14px; -fx-font-weight: bold;");

        movimientosLabel = new Label("Movimientos: 0");
        movimientosLabel.setStyle("-fx-text-fill: white;");

        pistaBtn = new Button("PISTA");
        deshacerBtn = new Button("DESHACER MOVIMIENTO");
        nuevoBtn = new Button("NUEVO JUEGO");

        HBox botones = new HBox(12, pistaBtn, deshacerBtn, nuevoBtn, movimientosLabel);
        botones.setAlignment(Pos.CENTER);

        VBox parteDeAbajo = new VBox(8);
        parteDeAbajo.getChildren().add(mensajeLabel);
        parteDeAbajo.getChildren().add(botones);
        parteDeAbajo.setAlignment(Pos.CENTER);
        parteDeAbajo.setPadding(new Insets(10));
        parteDeAbajo.setStyle("-fx-background-color: #094f1c;"); // verde más oscuro

        BorderPane raiz = new BorderPane();
        raiz.setCenter(mesa);
        raiz.setBottom(parteDeAbajo);

        escena = new Scene(raiz, 1000, 740);
    }

    private Pane crearZona(int alto) {
        Pane zona = new Pane();
        zona.setPrefSize(anchoCarta, alto);
        zona.setMinSize(anchoCarta, alto);
        zona.setMaxSize(anchoCarta, alto);
        zona.setStyle("-fx-background-color: rgba(255,255,255,0.10);"
                + "-fx-border-color: rgba(255,255,255,0.5);"
                + "-fx-border-radius: 5; -fx-background-radius: 5;");
        return zona;
    }

    public void actualizarPantalla(JuegoEightOff juego) {
        for (int i = 0; i < 8; i++) {
            dibujarColumna(juego, i);
        }

        for (int i = 0; i < 8; i++) {
            zonasCeldas[i].getChildren().clear();
            CartaInglesa carta = juego.getCelda(i);
            if (carta != null) {
                ImageView vista = crearVistaDeCarta(carta);
                if (estaMarcada(Lugar.CELDA, i)) {
                    vista.setEffect(new DropShadow(20, marcaColor));
                }
                zonasCeldas[i].getChildren().add(vista);
            }
        }

        for (int i = 0; i < 4; i++) {
            zonasFundaciones[i].getChildren().clear();
            CartaInglesa tope = juego.getTopeFundacion(i);
            if (tope != null) {
                zonasFundaciones[i].getChildren().add(crearVistaDeCarta(tope));
            } else {
                Label simbolo = new Label(juego.getPaloFundacion(i).getFigura());
                simbolo.setPrefSize(anchoCarta, altoCarta);
                simbolo.setAlignment(Pos.CENTER);
                simbolo.setStyle("-fx-text-fill: white; -fx-font-size: 30px;");
                zonasFundaciones[i].getChildren().add(simbolo);
            }
        }

        movimientosLabel.setText("Movimientos: " + juego.getCantidadMovimientos());

        if (juego.isGanado()) {
            mensajeLabel.setText("¡Felicidades, ganaste!");
        } else if (juego.isTerminado()) {
            mensajeLabel.setText("Fin del juego: ya no hay más movimientos posibles");
        }
        pistaBtn.setDisable(juego.isTerminado());
        deshacerBtn.setDisable(juego.isTerminado() || !juego.hayMovimientos());
    }

    private void dibujarColumna(JuegoEightOff juego, int i) {
        zonasColumnas[i].getChildren().clear();
        ListaSimple<CartaInglesa> columna = juego.getColumna(i);
        int cantidad = columna.size();

        int desplazamiento = 25;
        if (cantidad > 12) {
            desplazamiento = 17;
        }

        for (int j = 0; j < cantidad; j++) {
            ImageView vista = crearVistaDeCarta(columna.obtener(j));
            vista.setLayoutY(j * desplazamiento);
            // solo la última carta de la columna se puede marcar
            if (j == cantidad - 1 && estaMarcada(Lugar.COLUMNA, i)) {
                vista.setEffect(new DropShadow(20, marcaColor));
            }
            zonasColumnas[i].getChildren().add(vista);
        }
    }

    public void marcarCarta(Lugar lugar, int indice, boolean esPista) {
        marcaLugar = lugar;
        marcaIndice = indice;
        if (esPista) {
            marcaColor = Color.CYAN;
        } else {
            marcaColor = Color.YELLOW;
        }
    }

    public void quitarMarca() {
        marcaLugar = null;
        marcaIndice = -1;
    }

    private boolean estaMarcada(Lugar lugar, int indice) {
        return marcaLugar == lugar && marcaIndice == indice;
    }

    public void mostrarMensaje(String texto) {
        mensajeLabel.setText(texto);
    }

    public void mostrarAviso(String titulo, String texto) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();
    }

    public String describirPista(Movimiento m) {
        return "Pista: mueve el " + nombreCarta(m.getCarta())
                + " de " + nombreLugar(m.getOrigen(), m.getIndiceOrigen())
                + " a " + nombreLugar(m.getDestino(), m.getIndiceDestino());
    }

    private String nombreLugar(Lugar lugar, int indice) {
        if (lugar == Lugar.COLUMNA) {
            return "la columna " + (indice + 1);
        } else if (lugar == Lugar.CELDA) {
            return "la celda " + (indice + 1);
        } else {
            return "su fundación";
        }
    }

    private String nombreCarta(CartaInglesa carta) {
        int valor = carta.getValor();
        String valorTexto;
        if (valor == 14) {
            valorTexto = "As";
        } else if (valor == 11) {
            valorTexto = "J";
        } else if (valor == 12) {
            valorTexto = "Q";
        } else if (valor == 13) {
            valorTexto = "K";
        } else {
            valorTexto = "" + valor;
        }
        return valorTexto + " de " + carta.getPalo().name().toLowerCase();
    }

    private ImageView crearVistaDeCarta(CartaInglesa carta) {
        String nombreArchivo;
        if (carta.isFaceup()) {
            nombreArchivo = nombreArchivoDeCarta(carta);
        } else {
            nombreArchivo = "back.png";
        }

        Image imagen = imagenes.get(nombreArchivo);
        if (imagen == null) {
            imagen = new Image(getClass().getResourceAsStream("/Cartas/" + nombreArchivo));
            imagenes.put(nombreArchivo, imagen);
        }

        ImageView vista = new ImageView(imagen);
        vista.setFitWidth(anchoCarta);
        vista.setPreserveRatio(true);
        return vista;
    }

    private String nombreArchivoDeCarta(CartaInglesa carta) {
        String palo = carta.getPalo().name();
        String letraPalo;
        if (palo.equals("CORAZON")) {
            letraPalo = "c";
        } else if (palo.equals("DIAMANTE")) {
            letraPalo = "d";
        } else if (palo.equals("PICA")) {
            letraPalo = "p";
        } else {
            letraPalo = "t";
        }

        int valor = carta.getValor();
        String valorTexto;
        if (valor == 11) {
            valorTexto = "j";
        } else if (valor == 12) {
            valorTexto = "q";
        } else if (valor == 13) {
            valorTexto = "k";
        } else {
            valorTexto = "" + valor;
        }

        return letraPalo + valorTexto + ".png";
    }

    //getters para el controlador
    public Pane getZonaColumna(int i) {
        return zonasColumnas[i];
    }

    public Pane getZonaCelda(int i) {
        return zonasCeldas[i];
    }

    public Pane getZonaFundacion(int i) {
        return zonasFundaciones[i];
    }

    public Button getPistaBtn() {
        return pistaBtn;
    }

    public Button getDeshacerBtn() {
        return deshacerBtn;
    }

    public Button getNuevoBtn() {
        return nuevoBtn;
    }

    public Scene getEscena() {
        return escena;
    }
}