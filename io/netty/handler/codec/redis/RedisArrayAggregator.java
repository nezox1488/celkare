package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisArrayAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class RedisArrayAggregator extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final java.util.Deque depths;

    // ========== МЕТОДЫ ==========

    public RedisArrayAggregator() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.codec.redis.RedisArrayAggregator.depths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.redis.RedisMessage arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.handler.codec.redis.RedisArrayAggregator.decodeRedisArrayHeader, io.netty.util.ReferenceCountUtil.retain, java.util.Deque.isEmpty, java.util.Deque.peek, io.netty.handler.codec.redis.RedisArrayAggregator$AggregateState.access$000 и другие...
        // Доступ к полям: io.netty.handler.codec.redis.RedisArrayAggregator.depths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.redis.RedisMessage decodeRedisArrayHeader(io.netty.handler.codec.redis.ArrayHeaderRedisMessage arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "this codec doesn't support lon...", "bad length: "
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.redis.ArrayHeaderRedisMessage.isNull, io.netty.handler.codec.redis.ArrayHeaderRedisMessage.length, io.netty.handler.codec.CodecException.<init>, io.netty.handler.codec.redis.RedisArrayAggregator$AggregateState.<init>, java.util.Deque.push и другие...
        // Доступ к полям: io.netty.handler.codec.redis.ArrayRedisMessage.NULL_INSTANCE, io.netty.handler.codec.redis.ArrayRedisMessage.EMPTY_INSTANCE, io.netty.handler.codec.redis.RedisArrayAggregator.depths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.redis.RedisArrayAggregator.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
