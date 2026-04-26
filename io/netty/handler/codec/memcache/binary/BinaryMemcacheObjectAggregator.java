package io.netty.handler.codec.memcache.binary;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/binary/BinaryMemcacheObjectAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BinaryMemcacheObjectAggregator extends io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator {

    // ========== МЕТОДЫ ==========

    public BinaryMemcacheObjectAggregator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isStartMessage(io.netty.handler.codec.memcache.MemcacheObject arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.handler.codec.memcache.FullMemcacheMessage beginAggregation(io.netty.handler.codec.memcache.binary.BinaryMemcacheMessage arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheObjectAggregator.toFullRequest, io.netty.handler.codec.memcache.binary.BinaryMemcacheObjectAggregator.toFullResponse, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.memcache.binary.FullBinaryMemcacheRequest toFullRequest(io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest.key, io.netty.buffer.ByteBuf.retain, io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest.extras, io.netty.handler.codec.memcache.binary.DefaultFullBinaryMemcacheRequest.<init>, io.netty.handler.codec.memcache.binary.BinaryMemcacheRequest.magic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.memcache.binary.FullBinaryMemcacheResponse toFullResponse(io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 76
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse.key, io.netty.buffer.ByteBuf.retain, io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse.extras, io.netty.handler.codec.memcache.binary.DefaultFullBinaryMemcacheResponse.<init>, io.netty.handler.codec.memcache.binary.BinaryMemcacheResponse.magic и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBufHolder beginAggregation(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheObjectAggregator.beginAggregation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isStartMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.binary.BinaryMemcacheObjectAggregator.isStartMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
