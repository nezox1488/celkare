package io.netty.handler.timeout;

// Декомпилировано с демаппингом из: io/netty/handler/timeout/IdleStateHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class IdleStateHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final long MIN_TIMEOUT_NANOS;
    private final io.netty.channel.ChannelFutureListener writeListener;
    private final boolean observeOutput;
    private final long readerIdleTimeNanos;
    private final long writerIdleTimeNanos;
    private final long allIdleTimeNanos;
    private java.util.concurrent.ScheduledFuture readerIdleTimeout;
    private long lastReadTime;
    private boolean firstReaderIdleEvent;
    private java.util.concurrent.ScheduledFuture writerIdleTimeout;
    private long lastWriteTime;
    private boolean firstWriterIdleEvent;
    private java.util.concurrent.ScheduledFuture allIdleTimeout;
    private boolean firstAllIdleEvent;
    private byte state;
    private boolean reading;
    private long lastChangeCheckTimeStamp;
    private int lastMessageHashCode;
    private long lastPendingWriteBytes;

    // ========== МЕТОДЫ ==========

    public IdleStateHandler(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IdleStateHandler(long arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IdleStateHandler(boolean arg0, long arg1, long arg2, long arg3, java.util.concurrent.TimeUnit arg4) {
        // Байткод инструкций: 80
        // Строковые константы: "unit"
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.timeout.IdleStateHandler$1.<init>, java.lang.NullPointerException.<init>, java.util.concurrent.TimeUnit.toNanos, java.lang.Math.max и другие...
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.writeListener, io.netty.handler.timeout.IdleStateHandler.firstReaderIdleEvent, io.netty.handler.timeout.IdleStateHandler.firstWriterIdleEvent, io.netty.handler.timeout.IdleStateHandler.firstAllIdleEvent, io.netty.handler.timeout.IdleStateHandler.observeOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getReaderIdleTimeInMillis() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS, io.netty.handler.timeout.IdleStateHandler.readerIdleTimeNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getWriterIdleTimeInMillis() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS, io.netty.handler.timeout.IdleStateHandler.writerIdleTimeNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getAllIdleTimeInMillis() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: java.util.concurrent.TimeUnit.NANOSECONDS, io.netty.handler.timeout.IdleStateHandler.allIdleTimeNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.channel.Channel.isRegistered, io.netty.handler.timeout.IdleStateHandler.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRegistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.handler.timeout.IdleStateHandler.initialize, io.netty.channel.ChannelDuplexHandler.channelRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.initialize, io.netty.channel.ChannelDuplexHandler.channelActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.destroy, io.netty.channel.ChannelDuplexHandler.channelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.readerIdleTimeNanos, io.netty.handler.timeout.IdleStateHandler.allIdleTimeNanos, io.netty.handler.timeout.IdleStateHandler.reading, io.netty.handler.timeout.IdleStateHandler.firstAllIdleEvent, io.netty.handler.timeout.IdleStateHandler.firstReaderIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.ticksInNanos, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.readerIdleTimeNanos, io.netty.handler.timeout.IdleStateHandler.allIdleTimeNanos, io.netty.handler.timeout.IdleStateHandler.reading, io.netty.handler.timeout.IdleStateHandler.lastReadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.ChannelPromise.unvoid, io.netty.channel.ChannelHandlerContext.write, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.writerIdleTimeNanos, io.netty.handler.timeout.IdleStateHandler.allIdleTimeNanos, io.netty.handler.timeout.IdleStateHandler.writeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initialize(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 77
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.initOutputChanged, io.netty.handler.timeout.IdleStateHandler.ticksInNanos, io.netty.handler.timeout.IdleStateHandler$ReaderIdleTimeoutTask.<init>, io.netty.handler.timeout.IdleStateHandler.schedule, io.netty.handler.timeout.IdleStateHandler$WriterIdleTimeoutTask.<init> и другие...
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.state, io.netty.handler.timeout.IdleStateHandler.lastWriteTime, io.netty.handler.timeout.IdleStateHandler.lastReadTime, io.netty.handler.timeout.IdleStateHandler.readerIdleTimeNanos, java.util.concurrent.TimeUnit.NANOSECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long ticksInNanos() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.nanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    java.util.concurrent.ScheduledFuture schedule(io.netty.channel.ChannelHandlerContext arg0, java.lang.Runnable arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.schedule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void destroy() {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.state, io.netty.handler.timeout.IdleStateHandler.readerIdleTimeout, io.netty.handler.timeout.IdleStateHandler.writerIdleTimeout, io.netty.handler.timeout.IdleStateHandler.allIdleTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void channelIdle(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.timeout.IdleStateEvent arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.timeout.IdleStateEvent newIdleStateEvent(io.netty.handler.timeout.IdleState arg0, boolean arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "Unhandled: state=", ", first="
        // Вызовы методов: io.netty.handler.timeout.IdleState.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler$2.$SwitchMap$io$netty$handler$timeout$IdleState, io.netty.handler.timeout.IdleStateEvent.FIRST_ALL_IDLE_STATE_EVENT, io.netty.handler.timeout.IdleStateEvent.ALL_IDLE_STATE_EVENT, io.netty.handler.timeout.IdleStateEvent.FIRST_READER_IDLE_STATE_EVENT, io.netty.handler.timeout.IdleStateEvent.READER_IDLE_STATE_EVENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initOutputChanged(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.current, java.lang.System.identityHashCode
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.observeOutput, io.netty.handler.timeout.IdleStateHandler.lastMessageHashCode, io.netty.handler.timeout.IdleStateHandler.lastPendingWriteBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean hasOutputChanged(io.netty.channel.ChannelHandlerContext arg0, boolean arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.current, java.lang.System.identityHashCode и другие...
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.observeOutput, io.netty.handler.timeout.IdleStateHandler.lastChangeCheckTimeStamp, io.netty.handler.timeout.IdleStateHandler.lastWriteTime, io.netty.handler.timeout.IdleStateHandler.lastMessageHashCode, io.netty.handler.timeout.IdleStateHandler.lastPendingWriteBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$002(io.netty.handler.timeout.IdleStateHandler arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.lastWriteTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$102(io.netty.handler.timeout.IdleStateHandler arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.firstWriterIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$202(io.netty.handler.timeout.IdleStateHandler arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.firstAllIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$300(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.readerIdleTimeNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static boolean access$400(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.reading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$500(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.lastReadTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.concurrent.ScheduledFuture access$602(io.netty.handler.timeout.IdleStateHandler arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.readerIdleTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$700(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.firstReaderIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$702(io.netty.handler.timeout.IdleStateHandler arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.firstReaderIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$000(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.lastWriteTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$800(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.writerIdleTimeNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.concurrent.ScheduledFuture access$902(io.netty.handler.timeout.IdleStateHandler arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.writerIdleTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.firstWriterIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1000(io.netty.handler.timeout.IdleStateHandler arg0, io.netty.channel.ChannelHandlerContext arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.timeout.IdleStateHandler.hasOutputChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$1100(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.allIdleTimeNanos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.util.concurrent.ScheduledFuture access$1202(io.netty.handler.timeout.IdleStateHandler arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.allIdleTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$200(io.netty.handler.timeout.IdleStateHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.timeout.IdleStateHandler.firstAllIdleEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
