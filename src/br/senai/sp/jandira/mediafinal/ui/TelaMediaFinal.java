package br.senai.sp.jandira.mediafinal.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.LightBase;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class TelaMediaFinal extends Application {

    VBox painelResultado;
    TextField tfNota1 ;
    TextField tfNota2 ;
    TextField tfNota3 ;
    TextField tfNota4 ;
    TextField tfNomeAluno ;

    @Override
    public void start(Stage stage) throws Exception {
        stage.setWidth(600);
        //stage.setHeight(500);
        stage.setResizable(false);
        stage.setTitle("Média Final");

        //Criar painel principal (root)
        BorderPane root = new BorderPane();

        //Criar label com o título da tela
        Label titulo = new Label();
        titulo.setText("Escola SENAI \"Prof Vicente Amato\"");
        titulo.setStyle("-fx-font-size: 20; -fx-text-fill: white");
        titulo.setPadding(new Insets(10, 0, 10, 10));

        HBox painelSuperior = new HBox();
        painelSuperior.setStyle("-fx-background-color: #B6C6D2");
        painelSuperior.getChildren().addAll(titulo);


        //Criação formulário
        VBox painelFormulario = new VBox();
        painelFormulario.setStyle("-fx-background-color:#B6C6D2");
        painelFormulario.setPadding(new Insets(20));
        painelFormulario.setSpacing(5);

        Label lblNomeAluno = new Label("Nome do aluno:");
        Label lblNota1 = new Label("Nota 1:");
        Label lblNota2 = new Label("Nota 2:");
        Label lblNota3 = new Label("Nota 3:");
        Label lblNota4 = new Label("Nota 4:");

        tfNomeAluno = new TextField();
        tfNota1 = new TextField();
        tfNota2 = new TextField();
        tfNota3 = new TextField();
        tfNota4 = new TextField();

        painelFormulario.getChildren().addAll(
                lblNomeAluno, tfNomeAluno,
                lblNota1, tfNota1,
                lblNota2, tfNota2,
                lblNota3, tfNota3,
                lblNota4, tfNota4
        );

        VBox painelBotoes = new VBox();
        painelBotoes.setStyle("-fx-background-color:#B6C6D2");
        painelBotoes.setSpacing(15);
        painelBotoes.setAlignment(Pos.CENTER);
        painelBotoes.setPadding(new Insets(0, 15, 0, 0));

        Button btCalcularMedia = new Button("Calcular média");
        btCalcularMedia.setPrefWidth(150);
        btCalcularMedia.setPrefHeight(100);
        //btCalcularMedia.setPadding(new Insets(0, 10, 0, 0));

        Button btLimpar = new Button("Limpar");
        btLimpar.setPrefWidth(150);
        btLimpar.setPrefHeight(50);
        //btLimpar.setPadding(new Insets(0, 10, 0, 0));

        Button btSair = new Button("Sair");
        btSair.setPrefHeight(50);
        btSair.setPrefWidth(150);
        //btSair.setPadding(new Insets(0, 10, 0, 0));

        painelBotoes.getChildren().addAll(
                btCalcularMedia,
                btLimpar,
                btSair
        );
        painelResultado = new VBox();
        painelResultado.setPadding(new Insets(15));

        painelResultado.setStyle("-fx-background-color:#B6C6D2");
        Label lblResultados = new Label("Resultados: ");

        lblResultados.setStyle("-fx-font-size: 22; -fx-text-fill: white; -fx-font-weight: Bold");
        Label lblNomeResultado = new Label("Nome do aluno:");

        lblNomeResultado.setStyle("-fx-text-fill: white;");

        Label lblMediaFinal = new Label("Média Final: ");
        lblMediaFinal.setStyle("-fx-text-fill: white;");

        Label lblSituacao = new Label("Situação: ");
        lblSituacao.setStyle("-fx-text-fill: white;");
        painelResultado.getChildren().addAll(
                lblResultados, lblNomeResultado,
                lblMediaFinal, lblSituacao
        );

        //Adicionando conteúdo ao root
        root.setTop(painelSuperior);
        root.setCenter(painelFormulario);
        root.setRight(painelBotoes);
        root.setBottom(painelResultado);

        //Criar objeto scene
        Scene scene = new Scene(root);
        // Colocar a cena no stage(palco)
        stage.setScene(scene);

        stage.show();

        // ****INTERCEPTAR CLIQUES NOS BOTÕES***
        btCalcularMedia.setOnAction(e -> {

            if (validarEntradaDeDados()){
                String nomeAluno = tfNomeAluno.getText();
                lblNomeResultado.setText("Nome do aluno: "+ nomeAluno + ".");

                String nota1 = tfNota1.getText();
                String nota2 = tfNota2.getText();
                String nota3 = tfNota3.getText();
                String nota4 = tfNota4.getText();

                double media = calcularMedia(nota1,nota2,nota3,nota4);

                String mediaFormatada = String.format("%.2f", media);
                lblMediaFinal.setText("Media Final: "+ mediaFormatada + ".");

                //Retun APROVADO, REPROVADO OU RECUPERAÇÃO
                String situacao = definirSituacao(media);
                lblSituacao.setText("Situação: " + situacao + ".");
            }

        });

        btLimpar.setOnAction(e -> {
            tfNomeAluno.setText("");
            tfNota1.setText("");
            tfNota2.setText("");
            tfNota3.setText("");
            tfNota4.setText("");
            lblMediaFinal.setText("Media Final: ");
            lblSituacao.setText("Situação: ");
            lblNomeResultado.setText("Nome do aluno: ");
            painelResultado.setStyle("-fx-background-color:#B6C6D2");
            tfNomeAluno.requestFocus();
        });

        btSair.setOnAction(e -> {
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "Deseja realmente sair?",ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> resposta = alerta.showAndWait();

            if (resposta.get() == ButtonType.YES) {
                System.exit(0);
            }
        });
    }

    private double calcularMedia(String n1,String n2,String n3,String n4 ){
        //Passo uma String para um Double = Pega uma String e return para um Double
        double nota1 = Double.parseDouble(n1);
        double nota2 = Double.parseDouble(n2);
        double nota3 = Double.parseDouble(n3);
        double nota4 = Double.parseDouble(n4);
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        return media;
    }
    private String definirSituacao(double media){
        if (media < 4){
            painelResultado.setStyle("-fx-background-color: #ff0000");
            return "REPROVADO";
        } else if (media >= 6.0){
            painelResultado.setStyle("-fx-background-color: #4dff00");
            return "APROVADO";
        } else {
            painelResultado.setStyle("-fx-background-color: #ff8c00");
            return "RECUPERAÇÃO";
        }
    }

    private boolean validarEntradaDeDados(){
        if (tfNomeAluno.getText().isEmpty()){
            mostrarMensagem(Alert.AlertType.ERROR,"Preencha o nome do aluno!");
            tfNomeAluno.requestFocus();
            return false;
        } else if (tfNota1.getText().isEmpty()){
            mostrarMensagem(Alert.AlertType.ERROR,"Preencha a nota 1 do aluno!");
            tfNomeAluno.requestFocus();
            return false;
        } else if (tfNota2.getText().isEmpty()){
            mostrarMensagem(Alert.AlertType.ERROR,"Preencha a nota 2 do aluno!");
            tfNota2.requestFocus();
            return false;
        } else if (tfNota3.getText().isEmpty()) {
            mostrarMensagem(Alert.AlertType.ERROR,"Preencha a nota 3 do aluno!");
            tfNota3.requestFocus();
            return false;
        } else if (tfNota4.getText().isEmpty()) {
            mostrarMensagem(Alert.AlertType.ERROR,"Preencha a nota 4 do aluno!");
            tfNota4.requestFocus();
            return false;
        }
        return true;
    }

    private void mostrarMensagem(Alert.AlertType tipo, String mensagem){
        Alert alerta = new Alert(tipo,mensagem);
        alerta.showAndWait();
    }

}