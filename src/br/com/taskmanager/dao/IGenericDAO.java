package br.com.taskmanager.dao;

import java.util.List;

// O <T> significa que esta interface aceita "Qualquer Tipo" de objeto
public interface IGenericDAO<T> {
    
    void salvar(T objeto);
    
    List<T> listarTodas();
    
    void atualizar(T objeto);
    
    void remover(int id);
    
}