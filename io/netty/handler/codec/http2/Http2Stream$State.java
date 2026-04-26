package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Stream$State.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final enum Http2Stream$State extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http2.Http2Stream$State IDLE;
    public static final io.netty.handler.codec.http2.Http2Stream$State RESERVED_LOCAL;
    public static final io.netty.handler.codec.http2.Http2Stream$State RESERVED_REMOTE;
    public static final io.netty.handler.codec.http2.Http2Stream$State OPEN;
    public static final io.netty.handler.codec.http2.Http2Stream$State HALF_CLOSED_LOCAL;
    public static final io.netty.handler.codec.http2.Http2Stream$State HALF_CLOSED_REMOTE;
    public static final io.netty.handler.codec.http2.Http2Stream$State CLOSED;
    private final boolean localSideOpen;
    private final boolean remoteSideOpen;
    private static final io.netty.handler.codec.http2.Http2Stream$State[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.codec.http2.Http2Stream$State[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lio.netty.handler.codec.http2.Http2Stream$State;.clone
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Stream$State valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Http2Stream$State(java.lang.String arg0, int arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.localSideOpen, io.netty.handler.codec.http2.Http2Stream$State.remoteSideOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean localSideOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.localSideOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remoteSideOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.remoteSideOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
