package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2LocalFlowController$DefaultState.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class DefaultHttp2LocalFlowController$DefaultState implements io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Stream stream;
    private int window;
    private int processedWindow;
    private int initialStreamWindowSize;
    private float streamWindowUpdateRatio;
    private int lowerBound;
    private boolean endOfStream;
    static final boolean $assertionsDisabled;
    final io.netty.handler.codec.http2.DefaultHttp2LocalFlowController this$0;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2LocalFlowController$DefaultState(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0, io.netty.handler.codec.http2.Http2Stream arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.access$600
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.this$0, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.stream, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.streamWindowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void window(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.access$400, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.this$0, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.initialStreamWindowSize, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.processedWindow, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int windowSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int initialWindowSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.initialStreamWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void endOfStream(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.endOfStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float windowUpdateRatio() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.streamWindowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void windowUpdateRatio(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.access$400, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.this$0, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.streamWindowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incrementInitialStreamWindow(int arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.initialStreamWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incrementFlowControlWindows(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 47
        // Строковые константы: "Flow control window overflowed..."
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.id, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.stream, io.netty.handler.codec.http2.Http2Error.FLOW_CONTROL_ERROR, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.processedWindow, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void receiveFlowControlledFrame(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 38
        // Строковые константы: "Flow control window exceeded f..."
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http2.Http2Stream.id, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.lowerBound, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.stream, io.netty.handler.codec.http2.Http2Error.FLOW_CONTROL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void returnProcessedBytes(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 31
        // Строковые константы: "Attempting to return too many ..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.id, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.processedWindow, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.stream, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean consumeBytes(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.returnProcessedBytes, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.writeWindowUpdateIfNeeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int unconsumedBytes() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.processedWindow, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean writeWindowUpdateIfNeeded() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.writeWindowUpdate
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.endOfStream, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.initialStreamWindowSize, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.streamWindowUpdateRatio, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.processedWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeWindowUpdate() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 46
        // Строковые константы: "Attempting to return too many ..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.incrementFlowControlWindows, io.netty.handler.codec.http2.Http2Stream.id, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.access$700
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.initialStreamWindowSize, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.processedWindow, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.stream, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
