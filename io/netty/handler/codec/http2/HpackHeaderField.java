package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackHeaderField.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class HpackHeaderField {

    // ========== ПОЛЯ ==========
    static final int HEADER_ENTRY_OVERHEAD = 32;
    final java.lang.CharSequence name;
    final java.lang.CharSequence value;

    // ========== МЕТОДЫ ==========

    static long sizeOf(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    HpackHeaderField(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "name", "value"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.HpackHeaderField.name, io.netty.handler.codec.http2.HpackHeaderField.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final int size() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: io.netty.handler.codec.http2.HpackHeaderField.name, io.netty.handler.codec.http2.HpackHeaderField.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http2.HpackUtil.equalsConstantTime
        // Доступ к полям: io.netty.handler.codec.http2.HpackHeaderField.name, io.netty.handler.codec.http2.HpackHeaderField.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.HpackHeaderField.name, io.netty.handler.codec.http2.HpackHeaderField.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
