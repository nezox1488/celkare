package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyFrameDecoder {

    // ========== ПОЛЯ ==========
    private final int spdyVersion;
    private final int maxChunkSize;
    private final io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate delegate;
    private io.netty.handler.codec.spdy.SpdyFrameDecoder$State state;
    private byte flags;
    private int length;
    private int streamId;
    private int numSettings;

    // ========== МЕТОДЫ ==========

    public SpdyFrameDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpdyFrameDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate arg1, int arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "spdyVersion", "delegate", "maxChunkSize must be a positiv..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameDecoder.spdyVersion, io.netty.handler.codec.spdy.SpdyFrameDecoder.delegate, io.netty.handler.codec.spdy.SpdyFrameDecoder.maxChunkSize, io.netty.handler.codec.spdy.SpdyFrameDecoder$State.READ_COMMON_HEADER, io.netty.handler.codec.spdy.SpdyFrameDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 727
        // Строковые константы: "Invalid SPDY Version", "Invalid Frame Error", "Invalid SYN_STREAM Frame" и еще 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyFrameDecoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.skipBytes, io.netty.buffer.ByteBuf.getByte и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameDecoder$1.$SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State, io.netty.handler.codec.spdy.SpdyFrameDecoder.state, io.netty.handler.codec.spdy.SpdyFrameDecoder.streamId, io.netty.handler.codec.spdy.SpdyFrameDecoder.spdyVersion, io.netty.handler.codec.spdy.SpdyFrameDecoder.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean hasFlag(byte arg0, byte arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static io.netty.handler.codec.spdy.SpdyFrameDecoder$State getNextState(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameDecoder$State.READ_DATA_FRAME, io.netty.handler.codec.spdy.SpdyFrameDecoder$State.READ_SYN_STREAM_FRAME, io.netty.handler.codec.spdy.SpdyFrameDecoder$State.READ_SYN_REPLY_FRAME, io.netty.handler.codec.spdy.SpdyFrameDecoder$State.READ_RST_STREAM_FRAME, io.netty.handler.codec.spdy.SpdyFrameDecoder$State.READ_SETTINGS_FRAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isValidFrameHeader(int arg0, int arg1, byte arg2, int arg3) {
        // Байткод инструкций: 96
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
