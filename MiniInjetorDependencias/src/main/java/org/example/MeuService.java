package org.example;

import org.example.anotacoes.Componente;

@Componente
public class MeuService {

    private int variavel;

    public void teste(){
        System.out.println("TESTE " + variavel);
    }

    public int getVariavel() {
        return variavel;
    }

    public void setVariavel(int variavel) {
        this.variavel = variavel;
    }
}
