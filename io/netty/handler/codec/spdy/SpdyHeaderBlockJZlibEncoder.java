package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHeaderBlockJZlibEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SpdyHeaderBlockJZlibEncoder extends io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder {

    // ========== ПОЛЯ ==========
    private final com.jcraft.jzlib.Deflater z;
    private boolean finished;

    // ========== МЕТОДЫ ==========

    SpdyHeaderBlockJZlibEncoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 119
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)", "windowBits: " и еще 5
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder.<init>, com.jcraft.jzlib.Deflater.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.z, com.jcraft.jzlib.JZlib.W_ZLIB, io.netty.handler.codec.spdy.SpdyCodecUtil.SPDY_DICT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setInput(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.z, com.jcraft.jzlib.Deflater.next_in, com.jcraft.jzlib.Deflater.next_in_index, com.jcraft.jzlib.Deflater.avail_in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 151
        // Строковые константы: "compression failure: "
        // Числовые константы: 1.001
        // Вызовы методов: java.lang.Math.ceil, io.netty.buffer.ByteBufAllocator.heapBuffer, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.writerIndex и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.z, com.jcraft.jzlib.Deflater.next_in_index, com.jcraft.jzlib.Deflater.next_out_index, com.jcraft.jzlib.Deflater.next_in, com.jcraft.jzlib.Deflater.next_out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encode(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.spdy.SpdyHeadersFrame arg1) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Строковые константы: "frame"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder.encode, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release, io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.setInput и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.finished, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void end() {
        // Байткод инструкций: 21
        // Вызовы методов: com.jcraft.jzlib.Deflater.deflateEnd
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.finished, io.netty.handler.codec.spdy.SpdyHeaderBlockJZlibEncoder.z, com.jcraft.jzlib.Deflater.next_in, com.jcraft.jzlib.Deflater.next_out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
