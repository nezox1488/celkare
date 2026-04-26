package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/ArrayRedisMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ArrayRedisMessage extends io.netty.util.AbstractReferenceCounted implements io.netty.handler.codec.redis.RedisMessage {

    // ========== ПОЛЯ ==========
    private final java.util.List children;
    public static final io.netty.handler.codec.redis.ArrayRedisMessage NULL_INSTANCE;
    public static final io.netty.handler.codec.redis.ArrayRedisMessage EMPTY_INSTANCE;

    // ========== МЕТОДЫ ==========

    private ArrayRedisMessage() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, java.util.Collections.emptyList
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ArrayRedisMessage(java.util.List arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "children"
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.List children() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNull() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void deallocate() {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.redis.ArrayRedisMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.ReferenceCountUtil.touch
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "children="
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.List.size, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.redis.ArrayRedisMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ArrayRedisMessage(io.netty.handler.codec.redis.ArrayRedisMessage$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.redis.ArrayRedisMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
