package org.yaml.snakeyaml.introspector;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/introspector/Property.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Property implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final java.lang.Class type;

    // ========== МЕТОДЫ ==========

    public Property(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.introspector.Property.name, org.yaml.snakeyaml.introspector.Property.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.introspector.Property.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Class[] getActualTypeArguments();

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.introspector.Property.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: " of "
        // Вызовы методов: java.lang.StringBuilder.<init>, org.yaml.snakeyaml.introspector.Property.getName, java.lang.StringBuilder.append, org.yaml.snakeyaml.introspector.Property.getType, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(org.yaml.snakeyaml.introspector.Property arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getName, java.lang.String.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isWritable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReadable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void set(java.lang.Object arg0, java.lang.Object arg1) throws java.lang.Exception;

    public abstract java.lang.Object get(java.lang.Object arg0);

    public abstract java.util.List getAnnotations();

    public abstract java.lang.annotation.Annotation getAnnotation(java.lang.Class arg0);

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getName, java.lang.String.hashCode, org.yaml.snakeyaml.introspector.Property.getType, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.getName, java.lang.String.equals, org.yaml.snakeyaml.introspector.Property.getType, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.introspector.Property.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
