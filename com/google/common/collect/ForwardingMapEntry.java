package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingMapEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingMapEntry extends com.google.common.collect.ForwardingObject implements java.util.Map$Entry {

    // ========== МЕТОДЫ ==========

    protected ForwardingMapEntry() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.Map$Entry delegate();

    public java.lang.Object getKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.delegate, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.delegate, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object setValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.delegate, java.util.Map$Entry.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.delegate, java.util.Map$Entry.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.delegate, java.util.Map$Entry.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardEquals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.getKey, java.util.Map$Entry.getKey, com.google.common.base.Objects.equal, com.google.common.collect.ForwardingMapEntry.getValue, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardHashCode() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.getKey, com.google.common.collect.ForwardingMapEntry.getValue, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String standardToString() {
        // Байткод инструкций: 13
        // Строковые константы: "="
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.collect.ForwardingMapEntry.getKey, java.lang.StringBuilder.append, com.google.common.collect.ForwardingMapEntry.getValue, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMapEntry.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
