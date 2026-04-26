package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySession$PendingWrite.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SpdySession$PendingWrite {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.spdy.SpdyDataFrame spdyDataFrame;
    final io.netty.channel.ChannelPromise promise;

    // ========== МЕТОДЫ ==========

    SpdySession$PendingWrite(io.netty.handler.codec.spdy.SpdyDataFrame arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$PendingWrite.spdyDataFrame, io.netty.handler.codec.spdy.SpdySession$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fail(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyDataFrame.release, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.handler.codec.spdy.SpdySession$PendingWrite.spdyDataFrame, io.netty.handler.codec.spdy.SpdySession$PendingWrite.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
