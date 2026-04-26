package org.yaml.snakeyaml.constructor;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/constructor/Constructor$ConstructSequence.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Constructor$ConstructSequence implements org.yaml.snakeyaml.constructor.Construct {

    // ========== ПОЛЯ ==========
    final org.yaml.snakeyaml.constructor.Constructor this$0;

    // ========== МЕТОДЫ ==========

    protected Constructor$ConstructSequence(org.yaml.snakeyaml.constructor.Constructor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructSequence.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object construct(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 281
        // Строковые константы: "Set cannot be recursive.", "No suitable constructor with ", " arguments found for "
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getType, java.lang.Class.isAssignableFrom, org.yaml.snakeyaml.nodes.Node.isTwoStepsConstruction, org.yaml.snakeyaml.error.YAMLException.<init>, org.yaml.snakeyaml.constructor.Constructor.constructSet и другие...
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructSequence.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final java.lang.Class wrapIfPrimitive(java.lang.Class arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "Unexpected primitive "
        // Вызовы методов: java.lang.Class.isPrimitive, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.yaml.snakeyaml.error.YAMLException.<init> и другие...
        // Доступ к полям: java.lang.Integer.TYPE, java.lang.Float.TYPE, java.lang.Double.TYPE, java.lang.Boolean.TYPE, java.lang.Long.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void construct2ndStep(org.yaml.snakeyaml.nodes.Node arg0, java.lang.Object arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Immutable objects cannot be re..."
        // Вызовы методов: org.yaml.snakeyaml.nodes.Node.getType, java.lang.Class.isAssignableFrom, org.yaml.snakeyaml.constructor.Constructor.constructSequenceStep2, java.lang.Class.isArray, org.yaml.snakeyaml.constructor.Constructor.constructArrayStep2
        // Доступ к полям: org.yaml.snakeyaml.constructor.Constructor$ConstructSequence.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
