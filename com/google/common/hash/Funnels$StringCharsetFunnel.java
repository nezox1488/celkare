package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Funnels$StringCharsetFunnel.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Funnels$StringCharsetFunnel implements com.google.common.hash.Funnel, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;

    // ========== МЕТОДЫ ==========

    Funnels$StringCharsetFunnel(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void funnel(java.lang.CharSequence arg0, com.google.common.hash.PrimitiveSink arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.PrimitiveSink.putString
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "Funnels.stringFunnel(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.nio.charset.Charset.name, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.charset.Charset.equals
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.hashCode, java.nio.charset.Charset.hashCode
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Funnels$StringCharsetFunnel$SerializedForm.<init>
        // Доступ к полям: com.google.common.hash.Funnels$StringCharsetFunnel.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void funnel(java.lang.Object arg0, com.google.common.hash.PrimitiveSink arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Funnels$StringCharsetFunnel.funnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
