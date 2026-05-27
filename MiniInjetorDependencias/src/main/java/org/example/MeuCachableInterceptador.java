package org.example;

import org.example.anotacoes.MeuCachable;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

@org.example.anotacoes.Interceptador
public class MeuCachableInterceptador implements Interceptador {

    private final Map<Type, Object> cache = new HashMap<>();
    private final ElementType tipoDeAnotacao = ElementType.TYPE;

    @Override
    public Class<? extends Annotation> anotacaoAlvo() {
        return MeuCachable.class;
    }

    @Override
    public Object interceptar(Object objeto, Method metodo, Object[] args) throws Throwable {
        Class<?> tipoDoRetorno = metodo.getReturnType();

        if (!cache.containsKey(tipoDoRetorno)) {
            Object retorno = metodo.invoke(objeto, args);
            cache.put(tipoDoRetorno, retorno);
            return retorno;
        }

        return cache.get(tipoDoRetorno);
    }
}
