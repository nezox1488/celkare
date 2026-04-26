package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheRequestDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BinaryMemcacheRequestDecoder extends io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder {

    // ========== МЕТОДЫ ==========

    public BinaryMemcacheRequestDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheRequestDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BinaryMemcacheRequestDecoder(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest decodeHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest.<init>, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest.setMagic, io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest.setOpcode, io.netty.buffer.ByteBuf.readShort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest buildInvalidMessage() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest.<init>
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage buildInvalidMessage() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheRequestDecoder.buildInvalidMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage decodeHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheRequestDecoder.decodeHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
