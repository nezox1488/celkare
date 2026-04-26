package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisBulkStringAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class RedisBulkStringAggregator extends io.netty.handler.codec.MessageAggregator {

    // ========== МЕТОДЫ ==========

    public RedisBulkStringAggregator() {
        // Байткод инструкций: 4
        // Числовые константы: 536870912
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isStartMessage(io.netty.handler.codec.redis.RedisMessage arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(io.netty.handler.codec.redis.RedisMessage arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.handler.codec.redis.BulkStringRedisContent arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(io.netty.handler.codec.redis.RedisMessage arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentLengthInvalid(io.netty.handler.codec.redis.BulkStringHeaderRedisMessage arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.redis.BulkStringHeaderRedisMessage.bulkStringLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object newContinueResponse(io.netty.handler.codec.redis.BulkStringHeaderRedisMessage arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean closeAfterContinueResponse(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean ignoreContentAfterContinueResponse(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.redis.FullBulkStringRedisMessage beginAggregation(io.netty.handler.codec.redis.BulkStringHeaderRedisMessage arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.redis.FullBulkStringRedisMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBufHolder beginAggregation(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.beginAggregation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object newContinueResponse(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.newContinueResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isContentLengthInvalid(java.lang.Object arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.isContentLengthInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.isLastContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.isContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isStartMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.redis.RedisBulkStringAggregator.isStartMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
