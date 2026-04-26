package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheClientCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class BinaryMemcacheClientCodec extends io.netty.channel.CombinedChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private final boolean failOnMissingResponse;
    private final java.util.concurrent.atomic.AtomicLong requestResponseCounter;

    // ========== МЕТОДЫ ==========

    public BinaryMemcacheClientCodec() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BinaryMemcacheClientCodec(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BinaryMemcacheClientCodec(int arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.CombinedChannelDuplexHandler.<init>, java.util.concurrent.atomic.AtomicLong.<init>, io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec$Decoder.<init>, io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec$Encoder.<init>, io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.init
        // Доступ к полям: io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.requestResponseCounter, io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.failOnMissingResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$100(io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.failOnMissingResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.concurrent.atomic.AtomicLong access$200(io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.memcache.binary.BinaryMemcacheClientCodec.requestResponseCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
