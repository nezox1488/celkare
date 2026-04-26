package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingSet extends com.google.common.collect.ForwardingCollection implements java.util.Set {

    // ========== МЕТОДЫ ==========

    protected ForwardingSet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingCollection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.Set delegate();

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ForwardingSet.delegate, java.util.Set.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingSet.delegate, java.util.Set.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean standardRemoveAll(java.util.Collection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Sets.removeAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardEquals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Sets.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardHashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets.hashCodeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
