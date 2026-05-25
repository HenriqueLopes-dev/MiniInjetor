package org.example;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class EscaneamentoDeClasses {
    public List<Class<?>> escanear(){
        List<Class<?>> classes = new ArrayList<>();
        String pacoteRaiz = descobrirPacoteRaiz();
        String path = pacoteRaiz.replace('.', '/');
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL resource = classLoader.getResource(path);

        if (resource == null)
            throw new IllegalArgumentException("Pacote não encontrado: " + pacoteRaiz);

        File diretorio = new File(resource.getFile());
        encontrarClasses(diretorio, pacoteRaiz, classes);
        return classes;
    }

    private void encontrarClasses(File directory, String packageName, List<Class<?>> classes) {
        if (!directory.exists()) return;

        File[] files = directory.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (file.isDirectory())
                encontrarClasses(file, packageName + "." + file.getName(), classes);
            else if (file.getName().endsWith(".class")) {
                String className = packageName + '.' + file.getName().substring(0, file.getName().length() - 6);
                try {
                    classes.add(Class.forName(className));
                } catch (ClassNotFoundException e) {
                    System.err.println("Erro ao carregar a classe: " + className);
                }
            }
        }
    }

    private String descobrirPacoteRaiz() {
        return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE)
                .walk(stream -> stream
                        .filter(frame -> frame.getMethodName().equals("main"))
                        .findFirst()
                        .map(frame -> frame.getDeclaringClass().getPackageName())
                        .orElseThrow(() -> new IllegalStateException("Não foi possível determinar o pacote raiz automaticamente. O framework deve ser iniciado a partir de um método main."))
        );
    }

}
