package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/BulkStringHeaderRedisMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BulkStringHeaderRedisMessage implements io.netty.handler.codec.redis.RedisMessage {

    // ========== ПОЛЯ ==========
    private final int bulkStringLength;

    // ========== МЕТОДЫ ==========

    public BulkStringHeaderRedisMessage(int arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "bulkStringLength: ", " (expected: > 0)"
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.redis.RedisCodecException.<init>
        // Доступ к полям: io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.bulkStringLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int bulkStringLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.bulkStringLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isNull() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.bulkStringLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
