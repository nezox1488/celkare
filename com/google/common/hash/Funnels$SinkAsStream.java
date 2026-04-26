package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Funnels$SinkAsStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Funnels$SinkAsStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    final com.google.common.hash.PrimitiveSink sink;

    // ========== МЕТОДЫ ==========

    Funnels$SinkAsStream(com.google.common.hash.PrimitiveSink arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.OutputStream.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.Funnels$SinkAsStream.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.PrimitiveSink.putByte
        // Доступ к полям: com.google.common.hash.Funnels$SinkAsStream.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.PrimitiveSink.putBytes
        // Доступ к полям: com.google.common.hash.Funnels$SinkAsStream.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.hash.PrimitiveSink.putBytes
        // Доступ к полям: com.google.common.hash.Funnels$SinkAsStream.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Funnels.asOutputStream(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.hash.Funnels$SinkAsStream.sink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
