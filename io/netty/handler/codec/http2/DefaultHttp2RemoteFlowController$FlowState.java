package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2RemoteFlowController$FlowState.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2RemoteFlowController$FlowState implements io.netty.handler.codec.http2.StreamByteDistributor$StreamState {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Stream stream;
    private final java.util.Deque pendingWriteQueue;
    private int window;
    private long pendingBytes;
    private boolean markedWritable;
    private boolean writing;
    private boolean cancelled;
    static final boolean $assertionsDisabled;
    final io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController this$0;

    // ========== МЕТОДЫ ==========

    DefaultHttp2RemoteFlowController$FlowState(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.stream, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isWritable() {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.windowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.cancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2Stream stream() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean markedWritability() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void markedWritability(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.markedWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int windowSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void windowSize(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int writeAllocatedBytes(int arg0) {
        // Байткод инструкций: 200
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.peek, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.writableWindow, java.lang.Math.min, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled.size и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.writing, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.cancelled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int incrementStreamWindow(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 39
        // Строковые константы: "Window size overflow for strea..."
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.id, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$600, io.netty.handler.codec.http2.StreamByteDistributor.updateStreamableBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.window, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.stream, io.netty.handler.codec.http2.Http2Error.FLOW_CONTROL_ERROR, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writableWindow() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$700, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.window, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long pendingBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void enqueueFrame(io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Deque.peekLast, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.enqueueFrameWithoutMerge, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled.size, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$500, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled.merge
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void enqueueFrameWithoutMerge(io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Deque.offer, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled.size, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.incrementPendingBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasFrame() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Deque.isEmpty
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled peek() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Deque.peek
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void cancel(io.netty.handler.codec.http2.Http2Error arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "Stream closed before write cou..."
        // Вызовы методов: java.util.Deque.poll, io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.Http2Exception.streamError, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.writeError, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$600
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.cancelled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.writing, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingWriteQueue, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.stream, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void incrementPendingBytes(int arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$300, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.incrementPendingBytes, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$600, io.netty.handler.codec.http2.StreamByteDistributor.updateStreamableBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.pendingBytes, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decrementPendingBytes(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.incrementPendingBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decrementFlowControlWindow(int arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid window state when writ..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$800, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.incrementStreamWindow, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http2.Http2Exception.getMessage
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeError(io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg0, io.netty.handler.codec.http2.Http2Exception arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.access$500, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled.size, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.decrementPendingBytes, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled.error
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2Stream access$1300(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
