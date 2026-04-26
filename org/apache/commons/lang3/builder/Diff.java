package org.apache.commons.lang3.builder;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/builder/Diff.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Diff extends org.apache.commons.lang3.tuple.Pair {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final java.lang.reflect.Type type;
    private final java.lang.String fieldName;

    // ========== МЕТОДЫ ==========

    protected Diff(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.<init>, java.lang.Object.getClass, org.apache.commons.lang3.reflect.TypeUtils.getTypeArguments, java.lang.Class.getTypeParameters, java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.builder.Diff.type, org.apache.commons.lang3.builder.Diff.fieldName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.reflect.Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.Diff.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getFieldName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.builder.Diff.fieldName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "[%s: %s, %s]"
        // Вызовы методов: org.apache.commons.lang3.builder.Diff.getLeft, org.apache.commons.lang3.builder.Diff.getRight, java.lang.String.format
        // Доступ к полям: org.apache.commons.lang3.builder.Diff.fieldName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object setValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Cannot alter Diff object."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
