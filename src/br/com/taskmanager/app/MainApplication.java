package br.com.taskmanager.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File; // <--- IMPORT NOVO AQUI
import java.net.URL;

public class MainApplication extends Application {

    @Override
    public void start(Stage palcoPrincipal) throws Exception {

        // --- INICIALIZA O BANCO DE DADOS ---
        br.com.taskmanager.dao.Conexao.criarTabela();
        // -----------------------------------

        // 1. Apontamos diretamente para a pasta src onde você salvou o arquivo!
        File arquivo = new File("src/br/com/taskmanager/view/TelaPrincipal.fxml");

        // 2. Verificamos se você digitou o nome da pasta e do arquivo certinhos
        if (!arquivo.exists()) {
            System.out.println("❌ Erro fatal: O arquivo não está aqui: " + arquivo.getAbsolutePath());
            System.exit(1);
        }

        // 3. Convertemos o arquivo direto para URL e carregamos
        URL arquivoFXML = arquivo.toURI().toURL();
        Parent raiz = FXMLLoader.load(arquivoFXML);

        Scene cena = new Scene(raiz, 600, 400);

        palcoPrincipal.setTitle("TaskManager - Versão Gráfica");
        palcoPrincipal.setScene(cena);
        palcoPrincipal.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}