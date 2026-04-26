package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamBufferingEncoder$PendingStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class StreamBufferingEncoder$PendingStream {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelHandlerContext ctx;
    final int streamId;
    final java.util.Queue frames;

    // ========== МЕТОДЫ ==========

    StreamBufferingEncoder$PendingStream(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.frames, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.ctx, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void sendFrames() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.send
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.frames, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.ctx, io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void close(java.lang.Throwable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.release
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$PendingStream.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
