package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/Utf8Validator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Utf8Validator implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    private static final int UTF8_ACCEPT = 0;
    private static final int UTF8_REJECT = 12;
    private static final byte[] TYPES;
    private static final byte[] STATES;
    private int state;
    private int codep;
    private boolean checking;

    // ========== МЕТОДЫ ==========

    Utf8Validator() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8Validator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void check(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8Validator.checking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() {
        // Байткод инструкций: 19
        // Строковые константы: "bytes are not UTF-8"
        // Вызовы методов: io.netty.handler.codec.CorruptedFrameException.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8Validator.checking, io.netty.handler.codec.http.websocketx.Utf8Validator.codep, io.netty.handler.codec.http.websocketx.Utf8Validator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean process(byte arg0) throws java.lang.Exception {
        // Байткод инструкций: 50
        // Строковые константы: "bytes are not UTF-8"
        // Вызовы методов: io.netty.handler.codec.CorruptedFrameException.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8Validator.TYPES, io.netty.handler.codec.http.websocketx.Utf8Validator.state, io.netty.handler.codec.http.websocketx.Utf8Validator.codep, io.netty.handler.codec.http.websocketx.Utf8Validator.STATES, io.netty.handler.codec.http.websocketx.Utf8Validator.checking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isChecking() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.Utf8Validator.checking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
