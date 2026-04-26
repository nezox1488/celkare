package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedWriteHandler$3.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ChunkedWriteHandler$3 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final java.lang.Object val$pendingMessage;
    final io.netty.handler.stream.ChunkedWriteHandler$PendingWrite val$currentWrite;
    final io.netty.handler.stream.ChunkedInput val$chunks;
    final io.netty.handler.stream.ChunkedWriteHandler this$0;

    // ========== МЕТОДЫ ==========

    ChunkedWriteHandler$3(io.netty.handler.stream.ChunkedWriteHandler arg0, java.lang.Object arg1, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite arg2, io.netty.handler.stream.ChunkedInput arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$3.this$0, io.netty.handler.stream.ChunkedWriteHandler$3.val$pendingMessage, io.netty.handler.stream.ChunkedWriteHandler$3.val$currentWrite, io.netty.handler.stream.ChunkedWriteHandler$3.val$chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.handler.stream.ChunkedWriteHandler.access$100, io.netty.channel.ChannelFuture.cause, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.fail, io.netty.handler.stream.ChunkedInput.progress
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$3.val$pendingMessage, io.netty.handler.stream.ChunkedWriteHandler$3.val$currentWrite, io.netty.handler.stream.ChunkedWriteHandler$3.val$chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler$3.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
