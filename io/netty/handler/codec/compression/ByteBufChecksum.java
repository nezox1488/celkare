package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/ByteBufChecksum.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class ByteBufChecksum implements java.util.zip.Checksum {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method ADLER32_UPDATE_METHOD;
    private static final java.lang.reflect.Method CRC32_UPDATE_METHOD;
    private final io.netty.util.ByteProcessor updateProcessor;

    // ========== МЕТОДЫ ==========

    ByteBufChecksum() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.compression.ByteBufChecksum$1.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ByteBufChecksum.updateProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.reflect.Method updateByteBuffer(java.util.zip.Checksum arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "update"
        // Вызовы методов: io.netty.util.internal.PlatformDependent.javaVersion, java.lang.Object.getClass, java.lang.Class.getDeclaredMethod, java.nio.ByteBuffer.allocate, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.compression.ByteBufChecksum wrapChecksum(java.util.zip.Checksum arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "checksum"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.compression.ByteBufChecksum$ReflectiveByteBufChecksum.<init>, io.netty.handler.codec.compression.ByteBufChecksum$SlowByteBufChecksum.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ByteBufChecksum.ADLER32_UPDATE_METHOD, io.netty.handler.codec.compression.ByteBufChecksum.CRC32_UPDATE_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.handler.codec.compression.ByteBufChecksum.update, io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.handler.codec.compression.ByteBufChecksum.updateProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
