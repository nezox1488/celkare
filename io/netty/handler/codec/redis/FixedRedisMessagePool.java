package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/FixedRedisMessagePool.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class FixedRedisMessagePool implements io.netty.handler.codec.redis.RedisMessagePool {

    // ========== ПОЛЯ ==========
    private static final java.lang.String[] DEFAULT_SIMPLE_STRINGS;
    private static final java.lang.String[] DEFAULT_ERRORS;
    private static final long MIN_CACHED_INTEGER_NUMBER = -1;
    private static final long MAX_CACHED_INTEGER_NUMBER = 128;
    private static final int SIZE_CACHED_INTEGER_NUMBER = 129;
    public static final io.netty.handler.codec.redis.FixedRedisMessagePool INSTANCE;
    private final java.util.Map byteBufToSimpleStrings;
    private final java.util.Map stringToSimpleStrings;
    private final java.util.Map byteBufToErrors;
    private final java.util.Map stringToErrors;
    private final java.util.Map byteBufToIntegers;
    private final io.netty.util.collection.LongObjectMap longToIntegers;
    private final io.netty.util.collection.LongObjectMap longToByteBufs;

    // ========== МЕТОДЫ ==========

    private FixedRedisMessagePool() {
        // Байткод инструкций: 184
        // Числовые константы: -1, 128
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.lang.String.getBytes, io.netty.buffer.Unpooled.wrappedBuffer, io.netty.buffer.Unpooled.unreleasableBuffer и другие...
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.DEFAULT_SIMPLE_STRINGS, io.netty.handler.codec.redis.FixedRedisMessagePool.byteBufToSimpleStrings, io.netty.handler.codec.redis.FixedRedisMessagePool.stringToSimpleStrings, io.netty.util.CharsetUtil.UTF_8, io.netty.handler.codec.redis.FixedRedisMessagePool.DEFAULT_ERRORS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.redis.SimpleStringRedisMessage getSimpleString(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.stringToSimpleStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.redis.SimpleStringRedisMessage getSimpleString(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.byteBufToSimpleStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.redis.ErrorRedisMessage getError(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.stringToErrors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.redis.ErrorRedisMessage getError(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.byteBufToErrors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.redis.IntegerRedisMessage getInteger(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.LongObjectMap.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.longToIntegers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.redis.IntegerRedisMessage getInteger(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.byteBufToIntegers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getByteBufOfInteger(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.LongObjectMap.get
        // Доступ к полям: io.netty.handler.codec.redis.FixedRedisMessagePool.longToByteBufs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
