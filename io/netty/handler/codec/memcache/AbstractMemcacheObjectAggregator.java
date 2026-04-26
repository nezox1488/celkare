package io.netty.handler.codec.memcache;

// Декомпилировано с демаппингом из: io/netty/handler/codec/memcache/AbstractMemcacheObjectAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractMemcacheObjectAggregator extends io.netty.handler.codec.MessageAggregator {

    // ========== МЕТОДЫ ==========

    protected AbstractMemcacheObjectAggregator(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageAggregator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentMessage(io.netty.handler.codec.memcache.MemcacheObject arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.handler.codec.memcache.MemcacheContent arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(io.netty.handler.codec.memcache.MemcacheObject arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentLengthInvalid(io.netty.handler.codec.memcache.MemcacheMessage arg0, int arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.Object newContinueResponse(io.netty.handler.codec.memcache.MemcacheMessage arg0, int arg1, io.netty.channel.ChannelPipeline arg2) {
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

    protected java.lang.Object newContinueResponse(java.lang.Object arg0, int arg1, io.netty.channel.ChannelPipeline arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator.newContinueResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isContentLengthInvalid(java.lang.Object arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator.isContentLengthInvalid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isAggregated(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator.isAggregated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isLastContentMessage(io.netty.buffer.ByteBufHolder arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator.isLastContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.memcache.AbstractMemcacheObjectAggregator.isContentMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
