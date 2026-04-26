package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyFrameEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyFrameEncoder {

    // ========== ПОЛЯ ==========
    private final int version;

    // ========== МЕТОДЫ ==========

    public SpdyFrameEncoder(io.netty.handler.codec.spdy.SpdyVersion arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "spdyVersion"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.spdy.SpdyVersion.getVersion
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameEncoder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeControlFrameHeader(io.netty.buffer.ByteBuf arg0, int arg1, byte arg2, int arg3) {
        // Байткод инструкций: 20
        // Числовые константы: 32768
        // Вызовы методов: io.netty.buffer.ByteBuf.writeShort, io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBuf.writeMedium
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyFrameEncoder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf encodeDataFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, boolean arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 42
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.writeInt, io.netty.buffer.ByteBuf.writeByte
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeSynStreamFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2, byte arg3, boolean arg4, boolean arg5, io.netty.buffer.ByteBuf arg6) {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeSynReplyFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, boolean arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeRstStreamFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeSettingsFrame(io.netty.buffer.ByteBufAllocator arg0, io.netty.handler.codec.spdy.SpdySettingsFrame arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySettingsFrame.ids, java.util.Set.size, io.netty.handler.codec.spdy.SpdySettingsFrame.clearPreviouslyPersistedSettings, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodePingFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeGoAwayFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeHeadersFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, boolean arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf encodeWindowUpdateFrame(io.netty.buffer.ByteBufAllocator arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.spdy.SpdyFrameEncoder.writeControlFrameHeader, io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
