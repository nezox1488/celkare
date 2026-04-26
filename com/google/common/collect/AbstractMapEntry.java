package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractMapEntry implements java.util.Map$Entry {

    // ========== МЕТОДЫ ==========

    AbstractMapEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object getKey();

    public abstract java.lang.Object getValue();

    public java.lang.Object setValue(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.AbstractMapEntry.getKey, java.util.Map$Entry.getKey, com.google.common.base.Objects.equal, com.google.common.collect.AbstractMapEntry.getValue, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.AbstractMapEntry.getKey, com.google.common.collect.AbstractMapEntry.getValue, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "="
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.collect.AbstractMapEntry.getKey, java.lang.StringBuilder.append, com.google.common.collect.AbstractMapEntry.getValue, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
