package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamBufferingEncoder$Http2GoAwayException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class StreamBufferingEncoder$Http2GoAwayException extends io.netty.handler.codec.http2.Http2Exception {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1326785622777291198;
    private final int lastStreamId;
    private final long errorCode;
    private final byte[] debugData;

    // ========== МЕТОДЫ ==========

    public StreamBufferingEncoder$Http2GoAwayException(int arg0, long arg1, byte[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED, io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.lastStreamId, io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.errorCode, io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.debugData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int lastStreamId() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.lastStreamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long errorCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public byte[] debugData() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$Http2GoAwayException.debugData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
