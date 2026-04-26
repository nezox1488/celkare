package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2CodecUtil$SimpleChannelPromiseAggregator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2CodecUtil$SimpleChannelPromiseAggregator extends io.netty.channel.DefaultChannelPromise {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.ChannelPromise promise;
    private int expectedCount;
    private int doneCount;
    private java.lang.Throwable lastFailure;
    private boolean doneAllocating;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Http2CodecUtil$SimpleChannelPromiseAggregator(io.netty.channel.ChannelPromise arg0, io.netty.channel.Channel arg1, io.netty.util.concurrent.EventExecutor arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.<init>, io.netty.channel.ChannelPromise.isDone, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.$assertionsDisabled, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelPromise newPromise() {
        // Байткод инструкций: 19
        // Строковые константы: "Done allocating. No more promi..."
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.$assertionsDisabled, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocating, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.expectedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise doneAllocatingPromises() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.setPromise
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocating, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.expectedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean tryFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.allowFailure, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.allPromisesDone, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.tryPromise
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.lastFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelPromise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.allowFailure, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.allPromisesDone, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.setPromise
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.lastFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise setSuccess(java.lang.Void arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.awaitingPromises, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.allPromisesDone, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.setPromise
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySuccess(java.lang.Void arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.awaitingPromises, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.allPromisesDone, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.tryPromise
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean allowFailure() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.awaitingPromises
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.expectedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean awaitingPromises() {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.expectedCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean allPromisesDone() {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneCount, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.expectedCount, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.channel.ChannelPromise setPromise() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.DefaultChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.DefaultChannelPromise.setFailure
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.lastFailure, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean tryPromise() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelPromise.trySuccess, io.netty.channel.DefaultChannelPromise.trySuccess, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.DefaultChannelPromise.tryFailure
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.lastFailure, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Promise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySuccess(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.trySuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Promise setSuccess(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
