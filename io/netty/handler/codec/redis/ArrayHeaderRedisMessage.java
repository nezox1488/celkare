package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/ArrayHeaderRedisMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ArrayHeaderRedisMessage implements io.netty.handler.codec.redis.RedisMessage {

    // ========== ПОЛЯ ==========
    private final long length;

    // ========== МЕТОДЫ ==========

    public ArrayHeaderRedisMessage(long arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "length: ", " (expected: >= ", ")"
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.redis.RedisCodecException.<init>
        // Доступ к полям: io.netty.handler.codec.redis.ArrayHeaderRedisMessage.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long length() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.redis.ArrayHeaderRedisMessage.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isNull() {
        // Байткод инструкций: 11
        // Числовые константы: -1
        // Доступ к полям: io.netty.handler.codec.redis.ArrayHeaderRedisMessage.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Строковые константы: "length="
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.redis.ArrayHeaderRedisMessage.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
