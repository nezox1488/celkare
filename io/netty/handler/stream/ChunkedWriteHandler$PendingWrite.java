package io.netty.handler.stream;

// Декомпилировано с демаппингом из: io/netty/handler/stream/ChunkedWriteHandler$PendingWrite.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ChunkedWriteHandler$PendingWrite {

    // ========== ПОЛЯ ==========
    final java.lang.Object msg;
    final io.netty.channel.ChannelPromise promise;

    // ========== МЕТОДЫ ==========

    ChunkedWriteHandler$PendingWrite(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.msg, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fail(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release, io.netty.channel.ChannelPromise.tryFailure
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.msg, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void success(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelPromise.isDone, io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.progress, io.netty.channel.ChannelPromise.trySuccess
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void progress(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.ChannelProgressivePromise.tryProgress
        // Доступ к полям: io.netty.handler.stream.ChunkedWriteHandler$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
