package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/CompressionUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CompressionUtil {

    // ========== МЕТОДЫ ==========

    private CompressionUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void checkChecksum(io.netty.handler.codec.compression.ByteBufChecksum arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "stream corrupted: mismatching ..."
        // Вызовы методов: io.netty.handler.codec.compression.ByteBufChecksum.reset, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.compression.ByteBufChecksum.update, io.netty.handler.codec.compression.ByteBufChecksum.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.nio.ByteBuffer safeNioBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.internalNioBuffer, io.netty.buffer.ByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
