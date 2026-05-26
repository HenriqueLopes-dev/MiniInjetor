package org.example;

import org.example.anotacoes.Componente;
import org.example.anotacoes.MeuAutowired;
import org.example.anotacoes.MeuPost;

@Componente
public class OutroController {

    @MeuAutowired
    private MeuService service;

    @MeuPost
    public void outroPost(){
        service.setVariavel(10);
        service.teste();
    }
}
