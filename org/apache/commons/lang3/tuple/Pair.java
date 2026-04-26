package org.apache.commons.lang3.tuple;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/tuple/Pair.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Pair implements java.util.Map$Entry, java.lang.Comparable, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4954918890077093841;

    // ========== МЕТОДЫ ==========

    public Pair() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.lang3.tuple.Pair method7(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.tuple.ImmutablePair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.Object getLeft();

    public abstract java.lang.Object getRight();

    public final java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.getLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.getRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(org.apache.commons.lang3.tuple.Pair arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.builder.CompareToBuilder.<init>, org.apache.commons.lang3.tuple.Pair.getLeft, org.apache.commons.lang3.builder.CompareToBuilder.append, org.apache.commons.lang3.tuple.Pair.getRight, org.apache.commons.lang3.builder.CompareToBuilder.toComparison
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.getKey, java.util.Map$Entry.getKey, org.apache.commons.lang3.ObjectUtils.equals, org.apache.commons.lang3.tuple.Pair.getValue, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.getKey, java.lang.Object.hashCode, org.apache.commons.lang3.tuple.Pair.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.tuple.Pair.getLeft, org.apache.commons.lang3.tuple.Pair.getRight, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.getLeft, org.apache.commons.lang3.tuple.Pair.getRight, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.tuple.Pair.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
