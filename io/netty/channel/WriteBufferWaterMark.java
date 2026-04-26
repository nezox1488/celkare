package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/WriteBufferWaterMark.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class WriteBufferWaterMark {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_LOW_WATER_MARK = 32768;
    private static final int DEFAULT_HIGH_WATER_MARK = 65536;
    public static final io.netty.channel.WriteBufferWaterMark DEFAULT;
    private final int low;
    private final int high;

    // ========== МЕТОДЫ ==========

    public WriteBufferWaterMark(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.WriteBufferWaterMark.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WriteBufferWaterMark(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 39
        // Строковые константы: "write buffer's low water mark ...", "write buffer's high water mark...", "): "
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.WriteBufferWaterMark.low, io.netty.channel.WriteBufferWaterMark.high
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int low() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.WriteBufferWaterMark.low
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int high() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.WriteBufferWaterMark.high
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "WriteBufferWaterMark(low: ", ", high: ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.WriteBufferWaterMark.low, io.netty.channel.WriteBufferWaterMark.high
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
