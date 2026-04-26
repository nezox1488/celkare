package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/LimitingByteInput.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class LimitingByteInput implements org.jboss.marshalling.ByteInput {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.marshalling.LimitingByteInput$TooBigObjectException EXCEPTION;
    private final org.jboss.marshalling.ByteInput input;
    private final long limit;
    private long read;

    // ========== МЕТОДЫ ==========

    LimitingByteInput(org.jboss.marshalling.ByteInput arg0, long arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "The limit MUST be > 0"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.LimitingByteInput.input, io.netty.handler.codec.marshalling.LimitingByteInput.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.jboss.marshalling.ByteInput.available, io.netty.handler.codec.marshalling.LimitingByteInput.readable
        // Доступ к полям: io.netty.handler.codec.marshalling.LimitingByteInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.marshalling.LimitingByteInput.readable, org.jboss.marshalling.ByteInput.read
        // Доступ к полям: io.netty.handler.codec.marshalling.LimitingByteInput.input, io.netty.handler.codec.marshalling.LimitingByteInput.read, io.netty.handler.codec.marshalling.LimitingByteInput.EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.marshalling.LimitingByteInput.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.marshalling.LimitingByteInput.readable, org.jboss.marshalling.ByteInput.read
        // Доступ к полям: io.netty.handler.codec.marshalling.LimitingByteInput.input, io.netty.handler.codec.marshalling.LimitingByteInput.read, io.netty.handler.codec.marshalling.LimitingByteInput.EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.marshalling.LimitingByteInput.readable, org.jboss.marshalling.ByteInput.skip
        // Доступ к полям: io.netty.handler.codec.marshalling.LimitingByteInput.input, io.netty.handler.codec.marshalling.LimitingByteInput.read, io.netty.handler.codec.marshalling.LimitingByteInput.EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int readable(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.marshalling.LimitingByteInput.limit, io.netty.handler.codec.marshalling.LimitingByteInput.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
