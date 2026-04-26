package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2RemoteFlowController$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2RemoteFlowController$1 extends io.netty.handler.codec.http2.Http2ConnectionAdapter {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2RemoteFlowController$1(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionAdapter.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamAdded(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$000, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.<init>, io.netty.handler.codec.http2.Http2Stream.setProperty
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamActive(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$300, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$100, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$200, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.windowSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$100, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.cancel
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$1.this$0, io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamHalfClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$100, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.cancel
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_LOCAL, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$1.this$0, io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
