package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockZlibDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class SpdyHeaderBlockZlibDecoder extends io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BUFFER_CAPACITY = 4096;
    private static final io.netty.handler.codec.spdy.SpdyProtocolException INVALID_HEADER_BLOCK;
    private final java.util.zip.Inflater decompressor;
    private io.netty.buffer.ByteBuf decompressed;

    // ========== МЕТОДЫ ==========

    SpdyHeaderBlockZlibDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.<init>, java.util.zip.Inflater.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void decode(io.netty.buffer.ByteBufAllocator arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.spdy.SpdyHeadersFrame arg2) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.setInput, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompress, java.util.zip.Inflater.getRemaining, io.netty.buffer.ByteBuf.skipBytes
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressor, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.INVALID_HEADER_BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int setInput(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int decompress(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.spdy.SpdyHeadersFrame arg1) throws java.lang.Exception {
        // Байткод инструкций: 85
        // Строковые константы: "Received invalid header block"
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.ensureBuffer, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.writableBytes и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressed, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressor, io.netty.handler.codec.spdy.SpdyCodecUtil.SPDY_DICT, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.INVALID_HEADER_BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureBuffer(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.buffer.ByteBuf.ensureWritable
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void endHeaderBlock(io.netty.handler.codec.spdy.SpdyHeadersFrame arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.endHeaderBlock, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.releaseBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void end() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockRawDecoder.end, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.releaseBuffer, java.util.zip.Inflater.end
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseBuffer() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibDecoder.decompressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
