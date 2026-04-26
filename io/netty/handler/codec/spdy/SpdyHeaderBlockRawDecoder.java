package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockRawDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyHeaderBlockRawDecoder extends io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder {

    // ========== ПОЛЯ ==========
    private static final int LENGTH_FIELD_SIZE = 4;
    private final int maxHeaderSize;
    private io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State state;
    private io.netty.buffer.ByteBuf cumulation;
    private int headerSize;
    private int numHeaders;
    private int length;
    private java.lang.String name;

    // ========== МЕТОДЫ ==========

    public SpdyHeaderBlockRawDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "spdyVersion"
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.maxHeaderSize, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.READ_NUM_HEADERS, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readLengthField(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.spdy.SpdyCodecUtil.getSignedInt, io.netty.buffer.ByteBuf.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void decode(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.spdy.SpdyHeadersFrame arg2) throws java.lang.Exception {
        // Байткод инструкций: 63
        // Строковые константы: "headerBlock", "frame"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.decodeHeaderBlock, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.buffer и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.cumulation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decodeHeaderBlock(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.spdy.SpdyHeadersFrame arg1) throws java.lang.Exception {
        // Байткод инструкций: 463
        // Строковые константы: "UTF-8", "", "UTF-8" и еще 1
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.ordinal, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.readLengthField, io.netty.handler.codec.spdy.SpdyHeadersFrame.setInvalid и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$1.$SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.state, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.numHeaders, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.ERROR, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void endHeaderBlock(io.netty.handler.codec.spdy.SpdyHeadersFrame arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeadersFrame.setInvalid, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.releaseBuffer
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.state, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.headerSize, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.name, io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder$State.READ_NUM_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void end() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.releaseBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseBuffer() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.cumulation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
