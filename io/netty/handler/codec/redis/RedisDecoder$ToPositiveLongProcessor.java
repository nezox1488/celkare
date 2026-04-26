package io.netty.handler.codec.redis;

// Декомпилировано с демаппингом из: io/netty/handler/codec/redis/RedisDecoder$ToPositiveLongProcessor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class RedisDecoder$ToPositiveLongProcessor implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    private long result;

    // ========== МЕТОДЫ ==========

    private RedisDecoder$ToPositiveLongProcessor() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean process(byte arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Строковые константы: "bad byte in number: "
        // Числовые константы: 10
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.redis.RedisCodecException.<init>
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RedisDecoder$ToPositiveLongProcessor(io.netty.handler.codec.redis.RedisDecoder$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.redis.RedisDecoder$ToPositiveLongProcessor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
