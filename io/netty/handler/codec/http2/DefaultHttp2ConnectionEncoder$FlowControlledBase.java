package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ConnectionEncoder$FlowControlledBase.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class DefaultHttp2ConnectionEncoder$FlowControlledBase implements io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled, io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    protected final io.netty.handler.codec.http2.Http2Stream stream;
    protected io.netty.channel.ChannelPromise promise;
    protected boolean endOfStream;
    protected int padding;
    final io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2ConnectionEncoder$FlowControlledBase(io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder arg0, io.netty.handler.codec.http2.Http2Stream arg1, int arg2, boolean arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 26
        // Строковые константы: "padding must be >= 0"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.padding, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.endOfStream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.stream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeComplete() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.access$000, io.netty.handler.codec.http2.Http2LifecycleManager.closeStreamLocal
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.endOfStream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.stream, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder.flowController, io.netty.handler.codec.http2.Http2RemoteFlowController.channelHandlerContext, io.netty.channel.ChannelFuture.cause, io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionEncoder$FlowControlledBase.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
