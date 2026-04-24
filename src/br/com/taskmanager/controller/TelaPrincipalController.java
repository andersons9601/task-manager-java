package br.com.taskmanager.controller;

import br.com.taskmanager.dao.TarefaDAO;
import br.com.taskmanager.model.Tarefa;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class TelaPrincipalController {

    @FXML private TableView<Tarefa> tabelaTarefas;
    @FXML private TableColumn<Tarefa, String> colTitulo;
    @FXML private TableColumn<Tarefa, String> colDescricao;
    @FXML private TableColumn<Tarefa, Boolean> colStatus;

    @FXML private TextField txtTitulo;
    @FXML private TextField txtDescricao;
    @FXML private Button btnAdicionar; // <-- O botão que acabamos de mapear no FXML

    private ObservableList<Tarefa> listaDeTarefas;
    private TarefaDAO dao = new TarefaDAO(); 
    
    // Variável para guardar a tarefa que está sendo editada no momento
    private Tarefa tarefaEmEdicao = null; 

    @FXML
    public void initialize() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("concluida")); 

        listaDeTarefas = FXCollections.observableArrayList(dao.listarTodas());
        tabelaTarefas.setItems(listaDeTarefas);
    }

    @FXML
    void clicouAdicionar(ActionEvent event) {
        String tituloDigitado = txtTitulo.getText();
        String descricaoDigitada = txtDescricao.getText();

        if (tituloDigitado == null || tituloDigitado.trim().isEmpty()) {
            mostrarAviso("Atenção", "O título da tarefa é obrigatório!");
            return; 
        }

        if (tarefaEmEdicao == null) {
            // MODO DE CRIAÇÃO: Não tem ninguém sendo editado, então é uma tarefa nova
            Tarefa novaTarefa = new Tarefa(tituloDigitado, descricaoDigitada);
            dao.salvar(novaTarefa); 
        } else {
            // MODO DE EDIÇÃO: Atualiza a tarefa que estava guardada
            tarefaEmEdicao.setTitulo(tituloDigitado);
            tarefaEmEdicao.setDescricao(descricaoDigitada);
            dao.atualizar(tarefaEmEdicao);
            
            // Reseta o estado para voltar ao normal
            tarefaEmEdicao = null;
            btnAdicionar.setText("➕ Adicionar");
        }
        
        listaDeTarefas.setAll(dao.listarTodas()); 
        txtTitulo.clear();
        txtDescricao.clear();
    }

    @FXML
    void clicouEditar(ActionEvent event) {
        Tarefa selecionada = tabelaTarefas.getSelectionModel().getSelectedItem();
        
        if (selecionada != null) {
            // Guarda a tarefa na variável e joga os textos para os campos
            tarefaEmEdicao = selecionada;
            txtTitulo.setText(selecionada.getTitulo());
            txtDescricao.setText(selecionada.getDescricao());
            
            // Muda o visual do botão
            btnAdicionar.setText("🔄 Atualizar");
        } else {
            mostrarAviso("Atenção", "Por favor, selecione uma tarefa para editar.");
        }
    }

    @FXML
    void clicouConcluir(ActionEvent event) {
        Tarefa selecionada = tabelaTarefas.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            selecionada.setConcluida(true);
            dao.atualizar(selecionada); 
            tabelaTarefas.refresh(); 
        } else {
            mostrarAviso("Atenção", "Por favor, selecione uma tarefa primeiro.");
        }
    }

    @FXML
    void clicouRemover(ActionEvent event) {
        Tarefa selecionada = tabelaTarefas.getSelectionModel().getSelectedItem();
        
        if (selecionada != null) {
            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Confirmar Exclusão");
            confirmacao.setHeaderText(null);
            confirmacao.setContentText("Tem certeza que deseja excluir a tarefa: '" + selecionada.getTitulo() + "'?");

            Optional<ButtonType> resultado = confirmacao.showAndWait();
            
            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
                dao.remover(selecionada.getId()); 
                listaDeTarefas.remove(selecionada); 
            }
            
        } else {
            mostrarAviso("Atenção", "Por favor, selecione uma tarefa para remover.");
        }
    }

    private void mostrarAviso(String titulo, String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}