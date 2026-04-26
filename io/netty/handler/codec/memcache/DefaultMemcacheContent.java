package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/DefaultMemcacheContent.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultMemcacheContent extends io.netty.handler.codec.memcache.AbstractMemcacheObject implements io.netty.handler.codec.memcache.MemcacheContent {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf content;

    // ========== МЕТОДЫ ==========

    public DefaultMemcacheContent(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Content cannot be null."
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.memcache.DefaultMemcacheContent.replace
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.memcache.DefaultMemcacheContent.replace
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.memcache.DefaultMemcacheContent.replace
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObject.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.memcache.MemcacheContent touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.memcache.DefaultMemcacheContent.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Строковые константы: "(data: ", ", decoderResult: "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.memcache.DefaultMemcacheContent.content, io.netty.handler.codec.memcache.DefaultMemcacheContent.decoderResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.memcache.DefaultMemcacheContent.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
