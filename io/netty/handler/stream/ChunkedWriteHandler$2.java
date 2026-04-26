package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedWriteHandler$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ChunkedWriteHandler$2 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.handler.stream.ChunkedWriteHandler$PendingWrite val$currentWrite;
    final io.netty.handler.stream.ChunkedInput val$chunks;
    final io.netty.handler.stream.ChunkedWriteHandler this$0;

    // ========== МЕТОДЫ ==========

    ChunkedWriteHandler$2(io.netty.handler.stream.ChunkedWriteHandler arg0, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite arg1, io.netty.handler.stream.ChunkedInput arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$2.this$0, io.netty.handler.stream.ChunkedWriteHandler$2.val$currentWrite, io.netty.handler.stream.ChunkedWriteHandler$2.val$chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.stream.ChunkedInput.progress, io.netty.handler.stream.ChunkedInput.length, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.progress, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.success, io.netty.handler.stream.ChunkedWriteHandler.access$100
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$2.val$currentWrite, io.netty.handler.stream.ChunkedWriteHandler$2.val$chunks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.stream.ChunkedWriteHandler$2.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
