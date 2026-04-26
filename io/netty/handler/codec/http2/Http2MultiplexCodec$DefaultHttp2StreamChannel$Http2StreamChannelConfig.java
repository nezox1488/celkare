package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig extends io.netty.channel.DefaultChannelConfig {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel this$1;

    // ========== МЕТОДЫ ==========

    Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig(io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel arg0, io.netty.channel.Channel arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$Http2StreamChannelRecvByteBufAllocator.<init>, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.setRecvByteBufAllocator
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWriteBufferHighWaterMark() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferHighWaterMark, io.netty.handler.codec.http2.Http2MultiplexCodec.access$2400, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWriteBufferLowWaterMark() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.parent, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferLowWaterMark, io.netty.handler.codec.http2.Http2MultiplexCodec.access$2400, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.this$1, io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.MessageSizeEstimator getMessageSizeEstimator() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$FlowControlledFrameSizeEstimator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.WriteBufferWaterMark getWriteBufferWaterMark() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2MultiplexCodec$DefaultHttp2StreamChannel$Http2StreamChannelConfig.getWriteBufferHighWaterMark, io.netty.channel.WriteBufferWaterMark.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "allocator.newHandle() must ret..."
        // Вызовы методов: io.netty.channel.RecvByteBufAllocator.newHandle, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
