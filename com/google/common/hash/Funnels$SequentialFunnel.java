package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Funnels$SequentialFunnel.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Funnels$SequentialFunnel implements com.google.common.hash.Funnel, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.hash.Funnel elementFunnel;

    // ========== МЕТОДЫ ==========

    Funnels$SequentialFunnel(com.google.common.hash.Funnel arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.Funnels$SequentialFunnel.elementFunnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void funnel(java.lang.Iterable arg0, com.google.common.hash.PrimitiveSink arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.hash.Funnel.funnel
        // Доступ к полям: com.google.common.hash.Funnels$SequentialFunnel.elementFunnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Funnels.sequentialFunnel(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.hash.Funnels$SequentialFunnel.elementFunnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.google.common.hash.Funnels$SequentialFunnel.elementFunnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.hash.Funnels$SequentialFunnel.elementFunnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void funnel(java.lang.Object arg0, com.google.common.hash.PrimitiveSink arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Funnels$SequentialFunnel.funnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
