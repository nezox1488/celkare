package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2LocalFlowController.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2LocalFlowController implements io.netty.handler.codec.http2.Http2LocalFlowController {

    // ========== ПОЛЯ ==========
    public static final float DEFAULT_WINDOW_UPDATE_RATIO = 0.5;
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey stateKey;
    private io.netty.handler.codec.http2.Http2FrameWriter frameWriter;
    private io.netty.channel.ChannelHandlerContext ctx;
    private float windowUpdateRatio;
    private int initialWindowSize;
    private static final io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState REDUCED_FLOW_STATE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2LocalFlowController(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2LocalFlowController(io.netty.handler.codec.http2.Http2Connection arg0, float arg1, boolean arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "connection"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.windowUpdateRatio, io.netty.handler.codec.http2.Http2Connection.newKey, io.netty.handler.codec.http2.Http2Connection.connectionStream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.initialWindowSize, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.connection, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.DefaultHttp2LocalFlowController frameWriter(io.netty.handler.codec.http2.Http2FrameWriter arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "frameWriter"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void channelHandlerContext(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "ctx"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialWindowSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$WindowUpdateVisitor.<init>, io.netty.handler.codec.http2.Http2Connection.forEachActiveStream
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.initialWindowSize, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int initialWindowSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.initialWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int windowSize(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.windowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int initialWindowSize(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.initialWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void incrementWindowSize(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.incrementInitialStreamWindow
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean consumeBytes(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 61
        // Строковые константы: "numBytes must not be negative", "Returning bytes for the connec..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.isClosed и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int unconsumedBytes(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.unconsumedBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void checkValidRatio(float arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Invalid ratio: "
        // Вызовы методов: java.lang.Double.compare, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void windowUpdateRatio(float arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.checkValidRatio
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.windowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float windowUpdateRatio() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.windowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void windowUpdateRatio(io.netty.handler.codec.http2.Http2Stream arg0, float arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.checkValidRatio, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float windowUpdateRatio(io.netty.handler.codec.http2.Http2Stream arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState.windowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void receiveFlowControlledFrame(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.buffer.ByteBuf arg1, int arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 52
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.connectionState и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState connectionState() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.connectionStream, io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.connection, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState state(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isClosed(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.state
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http2.Http2LocalFlowController frameWriter(io.netty.handler.codec.http2.Http2FrameWriter arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Connection$PropertyKey access$000(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.REDUCED_FLOW_STATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.initialWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState access$300(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$400(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState access$500(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.connectionState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float access$600(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.windowUpdateRatio
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static io.netty.handler.codec.http2.Http2FrameWriter access$700(io.netty.handler.codec.http2.DefaultHttp2LocalFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2LocalFlowController.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
