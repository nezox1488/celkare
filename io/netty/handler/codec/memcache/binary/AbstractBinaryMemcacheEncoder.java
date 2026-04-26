package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/AbstractBinaryMemcacheEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBinaryMemcacheEncoder extends io.netty.handler.codec.memcache.AbstractMemcacheObjectEncoder {

    // ========== ПОЛЯ ==========
    private static final int MINIMUM_HEADER_SIZE = 24;

    // ========== МЕТОДЫ ==========

    public AbstractBinaryMemcacheEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf encodeMessage(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage.extrasLength, io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage.keyLength, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheEncoder.encodeHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void encodeExtras(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodeKey(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void encodeHeader(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage arg1);

    protected io.netty.buffer.ByteBuf encodeMessage(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.memcache.MemcacheMessage arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheEncoder.encodeMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
