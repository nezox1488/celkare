package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheResponseEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BinaryMemcacheResponseEncoder extends io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheEncoder {

    // ========== МЕТОДЫ ==========

    public BinaryMemcacheResponseEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encodeHeader(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse.magic, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse.opcode, io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse.keyLength, io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encodeHeader(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheResponseEncoder.encodeHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
