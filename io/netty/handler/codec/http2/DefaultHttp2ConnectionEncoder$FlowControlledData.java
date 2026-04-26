package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ConnectionEncoder$FlowControlledData.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2ConnectionEncoder$FlowControlledData extends io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.CoalescingBufferQueue queue;
    private int dataSize;
    final io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2ConnectionEncoder$FlowControlledData(io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder arg0, io.netty.handler.codec.http2.Http2Stream arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.<init>, io.netty.channel.ChannelPromise.channel, io.netty.channel.CoalescingBufferQueue.<init>, io.netty.channel.CoalescingBufferQueue.add, io.netty.channel.CoalescingBufferQueue.readableBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.queue, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.dataSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.dataSize, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.padding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void error(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.CoalescingBufferQueue.releaseAndFailAll, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.access$000, io.netty.handler.codec.http2.Http2LifecycleManager.onError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.queue, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: io.netty.channel.CoalescingBufferQueue.readableBytes, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.channel.ChannelPromise.addListener, io.netty.channel.CoalescingBufferQueue.remove, io.netty.channel.ChannelHandlerContext.write и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.queue, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.endOfStream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.dataSize, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.padding, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean merge(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1) {
        // Байткод инструкций: 41
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Object.getClass, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.size, io.netty.channel.CoalescingBufferQueue.copyTo, io.netty.channel.CoalescingBufferQueue.readableBytes, java.lang.Math.max
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.queue, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.dataSize, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.padding, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledData.endOfStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
