package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ConnectionEncoder$FlowControlledHeaders.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2ConnectionEncoder$FlowControlledHeaders extends io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Headers headers;
    private final int streamDependency;
    private final short weight;
    private final boolean exclusive;
    final io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2ConnectionEncoder$FlowControlledHeaders(io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder arg0, io.netty.handler.codec.http2.Http2Stream arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.headers, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.streamDependency, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.weight, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.exclusive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void error(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.access$000, io.netty.handler.codec.http2.Http2LifecycleManager.onError, io.netty.channel.ChannelPromise.tryFailure
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.access$100, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.access$200, io.netty.channel.ChannelPromise.isVoid, io.netty.channel.ChannelHandlerContext.newPromise и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.stream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.headers, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.endOfStream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledHeaders.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean merge(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
