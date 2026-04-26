package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedWriteHandler$4.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ChunkedWriteHandler$4 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final java.lang.Object val$pendingMessage;
    final io.netty.handler.stream.ChunkedWriteHandler$PendingWrite val$currentWrite;
    final io.netty.handler.stream.ChunkedInput val$chunks;
    final io.netty.channel.Channel val$channel;
    final io.netty.handler.stream.ChunkedWriteHandler this$0;

    // ========== МЕТОДЫ ==========

    ChunkedWriteHandler$4(io.netty.handler.stream.ChunkedWriteHandler arg0, java.lang.Object arg1, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite arg2, io.netty.handler.stream.ChunkedInput arg3, io.netty.channel.Channel arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$4.this$0, io.netty.handler.stream.ChunkedWriteHandler$4.val$pendingMessage, io.netty.handler.stream.ChunkedWriteHandler$4.val$currentWrite, io.netty.handler.stream.ChunkedWriteHandler$4.val$chunks, io.netty.handler.stream.ChunkedWriteHandler$4.val$channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.handler.stream.ChunkedWriteHandler.access$100, io.netty.channel.ChannelFuture.cause, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.fail, io.netty.handler.stream.ChunkedInput.progress
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$4.val$pendingMessage, io.netty.handler.stream.ChunkedWriteHandler$4.val$currentWrite, io.netty.handler.stream.ChunkedWriteHandler$4.val$chunks, io.netty.handler.stream.ChunkedWriteHandler$4.val$channel, io.netty.handler.stream.ChunkedWriteHandler$4.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler$4.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
