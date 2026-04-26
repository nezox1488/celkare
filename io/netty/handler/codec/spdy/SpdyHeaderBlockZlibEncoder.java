package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockZlibEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SpdyHeaderBlockZlibEncoder extends io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder {

    // ========== ПОЛЯ ==========
    private final java.util.zip.Deflater compressor;
    private boolean finished;

    // ========== МЕТОДЫ ==========

    SpdyHeaderBlockZlibEncoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)"
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.compressor, io.netty.handler.codec.spdy.SpdyCodecUtil.SPDY_DICT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int setInput(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.compressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator arg0, int arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.compressInto, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.ensureWritable, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean compressInto(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.writableBytes, java.util.zip.Deflater.deflate
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.compressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.spdy.SpdyHeadersFrame arg1) throws java.lang.Exception {
        // Байткод инструкций: 55
        // Строковые константы: "frame"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder.encode, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.setInput и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.finished, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void end() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.zip.Deflater.end, io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder.end
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.finished, io.netty.handler.codec.spdy.SpdyHeaderBlockZlibEncoder.compressor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
