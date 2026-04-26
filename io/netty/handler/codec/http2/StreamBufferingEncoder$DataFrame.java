package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/StreamBufferingEncoder$DataFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class StreamBufferingEncoder$DataFrame extends io.netty.handler.codec.http2.StreamBufferingEncoder$Frame {

    // ========== ПОЛЯ ==========
    final io.netty.buffer.ByteBuf data;
    final int padding;
    final boolean endOfStream;
    final io.netty.handler.codec.http2.StreamBufferingEncoder this$0;

    // ========== МЕТОДЫ ==========

    StreamBufferingEncoder$DataFrame(io.netty.handler.codec.http2.StreamBufferingEncoder arg0, io.netty.buffer.ByteBuf arg1, int arg2, boolean arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.<init>
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.this$0, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.data, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.padding, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.endOfStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void release(java.lang.Throwable arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder$Frame.release, io.netty.util.ReferenceCountUtil.safeRelease
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void send(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.StreamBufferingEncoder.writeData
        // Доступ к полям: io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.this$0, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.data, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.padding, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.endOfStream, io.netty.handler.codec.http2.StreamBufferingEncoder$DataFrame.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
