package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2RemoteFlowController$WritabilityMonitor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2RemoteFlowController$WritabilityMonitor implements io.netty.handler.codec.http2.StreamByteDistributor$Writer {

    // ========== ПОЛЯ ==========
    private boolean inWritePendingBytes;
    private long totalPendingBytes;
    final io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController this$0;

    // ========== МЕТОДЫ ==========

    private DefaultHttp2RemoteFlowController$WritabilityMonitor(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void write(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$100, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.writeAllocatedBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void channelWritabilityChange() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void stateCancelled(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void windowSize(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.windowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void incrementWindowSize(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.incrementStreamWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void enqueueFrame(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.enqueueFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void incrementPendingBytes(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.totalPendingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isWritable(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.isWritableConnection, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.isWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void writePendingBytes() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$900, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$600, io.netty.handler.codec.http2.StreamByteDistributor.distribute, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$1000
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.inWritePendingBytes, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initialWindowSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 46
        // Строковые константы: "Invalid initial window size: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$200
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isWritableConnection() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$800, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.windowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$1200
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.this$0, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.totalPendingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    DefaultHttp2RemoteFlowController$WritabilityMonitor(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
