package org.example;

import org.example.anotacoes.Componente;
import org.example.anotacoes.Interceptador;
import org.example.anotacoes.MeuAutowired;
import org.example.anotacoes.MeuPost;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MeuApplicationContext {
    private final Map<Class<?>, Object> container = new HashMap<>();
    private final EscaneamentoDeClasses scanner = new EscaneamentoDeClasses();

    public MeuApplicationContext() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        //advisors.add(new BeanAdvisor(new ComponentAnnotationMatcher(), new InstantiationProcessor()));
        List<Class<?>> classesEncontradas = scanner.escanear();

        for (Class<?> classe : classesEncontradas) {
            if (classe.isAnnotationPresent(Componente.class)) {
                Object instacia = classe.getDeclaredConstructor().newInstance();
                container.put(classe, instacia);
            }
        }

        for (Class<?> classe : classesEncontradas) {
            for (var field : classe.getDeclaredFields()) {
                if (field.isAnnotationPresent(MeuAutowired.class)) {
                    if (container.get(field.getType()) == null)
                        throw new RuntimeException("Não foi possível injetar a dependência "
                                + field.getType().getName() + " no campo " + field.getName());

                    field.setAccessible(true);
                    Object instancia = container.get(field.getType());

                    field.set(container.get(classe), instancia);
                }
            }
        }

        for (Class<?> classe : classesEncontradas) {
            if (!classe.isAnnotationPresent(Interceptador.class))
                continue;

            for (Class<?> classee : classesEncontradas){

            }


        }





        for (Object instancia : container.values()) {
            for (var metodo : instancia.getClass().getDeclaredMethods()) {
                if (metodo.isAnnotationPresent(MeuPost.class)) {
                    metodo.setAccessible(true);
                    metodo.invoke(instancia);
                }
            }
        }


    }

    public Object getBean(Class<?> classe) {
        return container.get(classe);
    }
}
