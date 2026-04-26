package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpObjectAggregator$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class HttpObjectAggregator$1 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelHandlerContext val$ctx;
    final io.netty.handler.codec.http.HttpObjectAggregator this$0;

    // ========== МЕТОДЫ ==========

    HttpObjectAggregator$1(io.netty.handler.codec.http.HttpObjectAggregator arg0, io.netty.channel.ChannelHandlerContext arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$1.this$0, io.netty.handler.codec.http.HttpObjectAggregator$1.val$ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Строковые константы: "Failed to send a 413 Request E..."
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.handler.codec.http.HttpObjectAggregator.access$000, io.netty.channel.ChannelFuture.cause, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.codec.http.HttpObjectAggregator$1.val$ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator$1.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
