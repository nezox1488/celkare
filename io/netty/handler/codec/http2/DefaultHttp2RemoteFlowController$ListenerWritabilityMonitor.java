package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor extends io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor implements io.netty.handler.codec.http2.Http2StreamVisitor {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2RemoteFlowController$Listener listener;
    final io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$Listener arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.this$0, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean visit(io.netty.handler.codec.http2.Http2Stream arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$100, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.isWritable, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritability, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.notifyWritabilityChanged
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void windowSize(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Caught unexpected exception fr..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.windowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkStateWritability, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incrementWindowSize(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.incrementWindowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkStateWritability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initialWindowSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.initialWindowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.isWritableConnection, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkAllWritabilityChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void enqueueFrame(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.enqueueFrame, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkConnectionThenStreamWritabilityChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void stateCancelled(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Caught unexpected exception fr..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkConnectionThenStreamWritabilityChanged, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void channelWritabilityChange() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$800, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritability, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$1200, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkAllWritabilityChanged
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkStateWritability(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.isWritable, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritability, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$800, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkAllWritabilityChanged, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.notifyWritabilityChanged
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyWritabilityChanged(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Caught Throwable from listener..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritability, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.access$1300, io.netty.handler.codec.http2.Http2RemoteFlowController$Listener.writabilityChanged, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$1400, io.netty.util.internal.logging.InternalLogger.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkConnectionThenStreamWritabilityChanged(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.isWritableConnection, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$800, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritability, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.checkAllWritabilityChanged, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.isWritable
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkAllWritabilityChanged() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$800, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.isWritableConnection, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritability, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$1100, io.netty.handler.codec.http2.Http2Connection.forEachActiveStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
