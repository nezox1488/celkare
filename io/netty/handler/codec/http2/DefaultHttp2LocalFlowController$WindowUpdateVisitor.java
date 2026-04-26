package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2LocalFlowController$WindowUpdateVisitor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2LocalFlowController$WindowUpdateVisitor implements io.netty.handler.codec.http2.Http2StreamVisitor {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.http2.Http2Exception$CompositeStreamException compositeException;
    private final int delta;
    final io.netty.handler.codec.http2.DefaultHttp2LocalFlowController this$0;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2LocalFlowController$WindowUpdateVisitor(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.this$0, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.delta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean visit(io.netty.handler.codec.http2.Http2Stream arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.access$300, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.incrementFlowControlWindows, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.incrementInitialStreamWindow, io.netty.handler.codec.http2.Http2Exception$StreamException.error, io.netty.handler.codec.http2.Http2Exception$CompositeStreamException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.this$0, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.delta, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.compositeException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void throwIfError() throws io.netty.handler.codec.http2.Http2Exception$CompositeStreamException {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.compositeException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
