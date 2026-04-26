package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamBufferingEncoder$Frame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class StreamBufferingEncoder$Frame {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelPromise promise;

    // ========== МЕТОДЫ ==========

    StreamBufferingEncoder$Frame(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void release(java.lang.Throwable arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void send(io.netty.channel.ChannelHandlerContext arg0, int arg1);

}
