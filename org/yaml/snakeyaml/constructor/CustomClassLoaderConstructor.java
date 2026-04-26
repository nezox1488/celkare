package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/CustomClassLoaderConstructor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CustomClassLoaderConstructor extends org.yaml.snakeyaml.constructor.Constructor {

    // ========== ПОЛЯ ==========
    private java.lang.ClassLoader loader;

    // ========== МЕТОДЫ ==========

    public CustomClassLoaderConstructor(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.constructor.CustomClassLoaderConstructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CustomClassLoaderConstructor(java.lang.Class arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Loader must be provided."
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>, java.lang.Class.getClassLoader, java.lang.NullPointerException.<init>
        // Доступ к полям: org.yaml.snakeyaml.constructor.CustomClassLoaderConstructor.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Class getClassForName(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Class.forName
        // Доступ к полям: org.yaml.snakeyaml.constructor.CustomClassLoaderConstructor.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
