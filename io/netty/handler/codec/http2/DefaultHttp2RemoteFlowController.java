package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2RemoteFlowController.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2RemoteFlowController implements io.netty.handler.codec.http2.Http2RemoteFlowController {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final int MIN_WRITABLE_CHUNK = 32768;
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey stateKey;
    private final io.netty.handler.codec.http2.StreamByteDistributor streamByteDistributor;
    private final io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState connectionState;
    private int initialWindowSize;
    private io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor monitor;
    private io.netty.channel.ChannelHandlerContext ctx;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2RemoteFlowController(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2RemoteFlowController(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.StreamByteDistributor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2RemoteFlowController(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$Listener arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.WeightedFairQueueByteDistributor.<init>, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2RemoteFlowController(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.StreamByteDistributor arg1, io.netty.handler.codec.http2.Http2RemoteFlowController$Listener arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "connection", "streamWriteDistributor"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Connection.newKey, io.netty.handler.codec.http2.Http2Connection.connectionStream, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.initialWindowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connection, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.streamByteDistributor, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.stateKey, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connectionState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelHandlerContext(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 15
        // Строковые константы: "ctx"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.channelWritabilityChanged, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.isChannelWritable, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.writePendingBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelHandlerContext channelHandlerContext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void initialWindowSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.initialWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int initialWindowSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.initialWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int windowSize(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.state, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.windowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isWritable(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.state, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.isWritable
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void channelWritabilityChanged() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.channelWritabilityChange
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateDependencyTree(int arg0, int arg1, short arg2, boolean arg3) {
        // Байткод инструкций: 47
        // Строковые константы: "Invalid weight", "A stream cannot depend on itse...", "childStreamId must be > 0. par..."
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.handler.codec.http2.StreamByteDistributor.updateDependencyTree
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.streamByteDistributor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isChannelWritable() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.isChannelWritable0
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isChannelWritable0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isWritable
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void listener(io.netty.handler.codec.http2.Http2RemoteFlowController$Listener arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.<init>, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incrementWindowSize(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.state, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.incrementWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFlowControlled(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "frame"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.state
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.$assertionsDisabled, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasFlowControlled(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.state, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.hasFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState state(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int connectionWindowSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState.windowSize
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connectionState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int minUsableChannelBytes() {
        // Байткод инструкций: 8
        // Числовые константы: 32768
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getWriteBufferLowWaterMark, java.lang.Math.max
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int maxUsableChannelBytes() {
        // Байткод инструкций: 25
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.bytesBeforeUnwritable, java.lang.Math.min, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.minUsableChannelBytes, java.lang.Math.max
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connectionState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writableBytes() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connectionWindowSize, io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.maxUsableChannelBytes, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void writePendingBytes() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor.writePendingBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2Connection$PropertyKey access$000(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.stateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState access$100(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.initialWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor access$300(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$500(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.StreamByteDistributor access$600(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.streamByteDistributor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$700(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connectionWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$FlowState access$800(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connectionState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$900(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.writableBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$1000(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.isChannelWritable0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int access$202(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0, int arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.initialWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.handler.codec.http2.Http2Connection access$1100(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1200(io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.isChannelWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.util.internal.logging.InternalLogger access$1400() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
