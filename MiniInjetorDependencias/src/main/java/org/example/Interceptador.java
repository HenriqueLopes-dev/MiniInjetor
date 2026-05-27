package org.example;

import java.lang.reflect.Method;

public interface Interceptador {
    Class<? extends java.lang.annotation.Annotation> anotacaoAlvo();

    Object interceptar(Object objetoReal, Method metodo, Object[] args) throws Throwable;
}