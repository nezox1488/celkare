package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/Constructor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Constructor extends org.yaml.snakeyaml.constructor.SafeConstructor {

    // ========== МЕТОДЫ ==========

    public Constructor() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(org.yaml.snakeyaml.LoaderOptions arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.checkRoot, org.yaml.snakeyaml.TypeDescription.<init>, org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(java.lang.Class arg0, org.yaml.snakeyaml.LoaderOptions arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.checkRoot, org.yaml.snakeyaml.TypeDescription.<init>, org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Class checkRoot(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Root class must be provided."
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Constructor(org.yaml.snakeyaml.TypeDescription arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(org.yaml.snakeyaml.TypeDescription arg0, org.yaml.snakeyaml.LoaderOptions arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(org.yaml.snakeyaml.TypeDescription arg0, java.util.Collection arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(org.yaml.snakeyaml.TypeDescription arg0, java.util.Collection arg1, org.yaml.snakeyaml.LoaderOptions arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "Root type must be provided."
        // Вызовы методов: org.yaml.snakeyaml.constructor.SafeConstructor.<init>, java.lang.NullPointerException.<init>, org.yaml.snakeyaml.constructor.Constructor$ConstructYamlObject.<init>, java.util.Map.put, org.yaml.snakeyaml.TypeDescription.getType и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor.yamlConstructors, org.yaml.snakeyaml.constructor.Constructor.rootTag, org.yaml.snakeyaml.constructor.Constructor.yamlClassConstructors, org.yaml.snakeyaml.nodes.NodeId.scalar, org.yaml.snakeyaml.nodes.NodeId.mapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.check, java.lang.Class.forName, org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Constructor(java.lang.String arg0, org.yaml.snakeyaml.LoaderOptions arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.check, java.lang.Class.forName, org.yaml.snakeyaml.constructor.Constructor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final java.lang.String check(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Root type must be provided.", "Root type must be provided."
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.trim, java.lang.String.length, org.yaml.snakeyaml.error.YAMLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Class getClassForNode(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 47
        // Строковые константы: "Class not found: "
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getTag, java.util.Map.get, org.yaml.snakeyaml.nodes.Tag.getClassName, org.yaml.snakeyaml.constructor.Constructor.getClassForName, java.lang.StringBuilder.<init>
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor.typeTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Class getClassForName(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
