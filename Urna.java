import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Urna extends Application {

    private final TextField visor = new TextField();
    private final Label mensagem = new Label();

    @Override
    public void start(Stage palco) {
        visor.setEditable(false);

        GridPane teclado = new GridPane();
        teclado.setHgap(10);
        teclado.setVgap(10);

        // botões de 1 a 9
        for (int i = 1; i <= 9; i++) {
            teclado.add(criarDigito(i), (i - 1) % 3, (i - 1) / 3);
        }
        teclado.add(criarDigito(0), 1, 3);

        Button corrige = new Button("CORRIGE");
        corrige.setOnAction(e -> visor.clear());

        Button confirma = new Button("CONFIRMA");
        confirma.setOnAction(e -> confirmar());

        teclado.add(corrige, 0, 4);
        teclado.add(confirma, 1, 4, 2, 1);

        VBox raiz = new VBox(10, visor, teclado, mensagem);
        raiz.setPadding(new Insets(10));

        palco.setTitle("Urna");
        palco.setScene(new Scene(raiz));
        palco.show();
    }

    private Button criarDigito(int numero) {
        Button botao = new Button(String.valueOf(numero));
        botao.setMaxWidth(Double.MAX_VALUE);
        botao.setOnAction(e -> {
            if (visor.getText().length() < 2) {
                visor.appendText(botao.getText());
            }
        });
        return botao;
    }

    private void confirmar() {
        try {
        	Candidato.porNumero(Integer.parseInt(visor.getText())).votar();
            mensagem.setText("Voto computado!");
        } catch (IllegalArgumentException e) {
            mensagem.setText("Número inválido");
        }
        visor.clear();
    }

    public static void main(String[] args) {
        launch(args); // abre a janela e chama o start
    }
}