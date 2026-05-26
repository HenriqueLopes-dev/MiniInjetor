package org.example;

import org.example.anotacoes.Componente;
import org.example.anotacoes.MeuAutowired;
import org.example.anotacoes.MeuPost;

@Componente
public class MinhaController {

    @MeuAutowired
    private MeuService service;

    @MeuPost
    public void teste(){
        service.setVariavel(5);
        service.teste();
    }
}
