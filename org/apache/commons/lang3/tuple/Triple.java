package org.apache.commons.lang3.tuple;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/tuple/Triple.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Triple implements java.lang.Comparable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    public Triple() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.tuple.Triple method7(java.lang.Object arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.tuple.ImmutableTriple.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object getLeft();

    public abstract java.lang.Object getMiddle();

    public abstract java.lang.Object getRight();

    public int compareTo(org.apache.commons.lang3.tuple.Triple arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.builder.CompareToBuilder.<init>, org.apache.commons.lang3.tuple.Triple.getLeft, org.apache.commons.lang3.builder.CompareToBuilder.append, org.apache.commons.lang3.tuple.Triple.getMiddle, org.apache.commons.lang3.tuple.Triple.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.commons.lang3.tuple.Triple.getLeft, org.apache.commons.lang3.ObjectUtils.equals, org.apache.commons.lang3.tuple.Triple.getMiddle, org.apache.commons.lang3.tuple.Triple.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.commons.lang3.tuple.Triple.getLeft, java.lang.Object.hashCode, org.apache.commons.lang3.tuple.Triple.getMiddle, org.apache.commons.lang3.tuple.Triple.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "(", ",", "," и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.tuple.Triple.getLeft, org.apache.commons.lang3.tuple.Triple.getMiddle, org.apache.commons.lang3.tuple.Triple.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.lang3.tuple.Triple.getLeft, org.apache.commons.lang3.tuple.Triple.getMiddle, org.apache.commons.lang3.tuple.Triple.getRight, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.tuple.Triple.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
