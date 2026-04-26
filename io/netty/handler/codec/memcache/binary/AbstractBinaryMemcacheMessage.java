package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/AbstractBinaryMemcacheMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractBinaryMemcacheMessage extends io.netty.handler.codec.memcache.AbstractMemcacheObject implements io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage {

    // ========== ПОЛЯ ==========
    private io.netty.buffer.ByteBuf key;
    private io.netty.buffer.ByteBuf extras;
    private byte magic;
    private byte opcode;
    private short keyLength;
    private byte extrasLength;
    private byte dataType;
    private int totalBodyLength;
    private int opaque;
    private long cas;

    // ========== МЕТОДЫ ==========

    protected AbstractBinaryMemcacheMessage(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.<init>, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.key, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.keyLength, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extras, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extrasLength, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.totalBodyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf key() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf extras() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setKey(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.ByteBuf.release, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.key, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.keyLength, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.totalBodyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setExtras(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.ByteBuf.release, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extras, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extrasLength, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.totalBodyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte magic() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.magic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setMagic(byte arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.magic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long cas() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.cas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setCas(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.cas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int opaque() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setOpaque(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int totalBodyLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.totalBodyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setTotalBodyLength(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.totalBodyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte dataType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.dataType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setDataType(byte arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.dataType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte extrasLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extrasLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setExtrasLength(byte arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extrasLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short keyLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.keyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setKeyLength(short arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.keyLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte opcode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.opcode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage setOpcode(byte arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.opcode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.key, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.key, io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheMessage touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheMessage retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheMessage retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.binary.AbstractBinaryMemcacheMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
