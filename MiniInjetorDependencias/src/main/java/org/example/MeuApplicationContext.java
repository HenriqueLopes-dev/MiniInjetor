package org.example;

import org.example.anotacoes.Componente;
import org.example.anotacoes.MeuAutowired;
import org.example.anotacoes.MeuPost;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MeuApplicationContext {
    private final Map<Class<?>, Object> container = new HashMap<>();
    private final List<?> advisors = new ArrayList<>();
    private final EscaneamentoDeClasses scanner = new EscaneamentoDeClasses();

    public MeuApplicationContext() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        var classesEncontradas = scanner.escanear();

        for (Class<?> classe : classesEncontradas) {
            if (classe.isAnnotationPresent(Componente.class)) {
                Object instancia = classe.getDeclaredConstructor().newInstance();
                container.put(classe, instancia);
            }
        }

        for (Map.Entry<Class<?>, Object> entry : container.entrySet()) {
            Class<?> classe = entry.getKey();
            Object beanInstance = entry.getValue();

            for (var field : classe.getDeclaredFields()) {
                if (field.isAnnotationPresent(MeuAutowired.class)) {
                    Object dependencia = container.get(field.getType());
                    if (dependencia == null)
                        throw new RuntimeException("Não foi possível injetar a dependência "
                                + field.getType().getName() + " no campo " + field.getName());

                    field.setAccessible(true);
                    field.set(beanInstance, dependencia);
                }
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
