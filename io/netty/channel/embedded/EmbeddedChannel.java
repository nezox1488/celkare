package io.netty.channel.embedded;

// Декомпилировано с демаппингом из: io/netty/channel/embedded/EmbeddedChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EmbeddedChannel extends io.netty.channel.AbstractChannel {

    // ========== ПОЛЯ ==========
    private static final java.net.SocketAddress LOCAL_ADDRESS;
    private static final java.net.SocketAddress REMOTE_ADDRESS;
    private static final io.netty.channel.ChannelHandler[] EMPTY_HANDLERS;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA_NO_DISCONNECT;
    private static final io.netty.channel.ChannelMetadata METADATA_DISCONNECT;
    private final io.netty.channel.embedded.EmbeddedEventLoop loop;
    private final io.netty.channel.ChannelFutureListener recordExceptionListener;
    private final io.netty.channel.ChannelMetadata metadata;
    private final io.netty.channel.ChannelConfig config;
    private java.util.Queue inboundMessages;
    private java.util.Queue outboundMessages;
    private java.lang.Throwable lastException;
    private io.netty.channel.embedded.EmbeddedChannel$State state;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public EmbeddedChannel() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.EMPTY_HANDLERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(io.netty.channel.ChannelId arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.EMPTY_HANDLERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(io.netty.channel.ChannelHandler[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannelId.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(boolean arg0, io.netty.channel.ChannelHandler[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannelId.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(boolean arg0, boolean arg1, io.netty.channel.ChannelHandler[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannelId.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(io.netty.channel.ChannelId arg0, io.netty.channel.ChannelHandler[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(io.netty.channel.ChannelId arg0, boolean arg1, io.netty.channel.ChannelHandler[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(io.netty.channel.ChannelId arg0, boolean arg1, boolean arg2, io.netty.channel.ChannelHandler[] arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.channel.embedded.EmbeddedEventLoop.<init>, io.netty.channel.embedded.EmbeddedChannel$1.<init>, io.netty.channel.embedded.EmbeddedChannel.metadata, io.netty.channel.DefaultChannelConfig.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop, io.netty.channel.embedded.EmbeddedChannel.recordExceptionListener, io.netty.channel.embedded.EmbeddedChannel.metadata, io.netty.channel.embedded.EmbeddedChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EmbeddedChannel(io.netty.channel.ChannelId arg0, boolean arg1, io.netty.channel.ChannelConfig arg2, io.netty.channel.ChannelHandler[] arg3) {
        // Байткод инструкций: 30
        // Строковые константы: "config"
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.channel.embedded.EmbeddedEventLoop.<init>, io.netty.channel.embedded.EmbeddedChannel$1.<init>, io.netty.channel.embedded.EmbeddedChannel.metadata, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop, io.netty.channel.embedded.EmbeddedChannel.recordExceptionListener, io.netty.channel.embedded.EmbeddedChannel.metadata, io.netty.channel.embedded.EmbeddedChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.channel.ChannelMetadata metadata(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.METADATA_DISCONNECT, io.netty.channel.embedded.EmbeddedChannel.METADATA_NO_DISCONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setup(boolean arg0, io.netty.channel.ChannelHandler[] arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "handlers"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.embedded.EmbeddedChannel.pipeline, io.netty.channel.embedded.EmbeddedChannel$2.<init>, io.netty.channel.ChannelPipeline.addLast, io.netty.channel.embedded.EmbeddedEventLoop.register
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop, io.netty.channel.embedded.EmbeddedChannel.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register() throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.embedded.EmbeddedEventLoop.register, io.netty.channel.ChannelFuture.isDone, java.lang.AssertionError.<init>, io.netty.channel.ChannelFuture.cause, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop, io.netty.channel.embedded.EmbeddedChannel.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.channel.DefaultChannelPipeline newChannelPipeline() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel$EmbeddedChannelPipeline.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.metadata
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.state, io.netty.channel.embedded.EmbeddedChannel$State.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.state, io.netty.channel.embedded.EmbeddedChannel$State.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Queue inboundMessages() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.inboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Queue lastInboundBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.inboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Queue outboundMessages() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ArrayDeque.<init>
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.outboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Queue lastOutboundBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.outboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readInbound() {
        // Байткод инструкций: 13
        // Строковые константы: "Caller of readInbound() will h..."
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.poll, io.netty.util.ReferenceCountUtil.touch
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.inboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object readOutbound() {
        // Байткод инструкций: 13
        // Строковые константы: "Caller of readOutbound() will ..."
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.poll, io.netty.util.ReferenceCountUtil.touch
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.outboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean writeInbound(java.lang.Object[] arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.ensureOpen, io.netty.channel.embedded.EmbeddedChannel.isNotEmpty, io.netty.channel.embedded.EmbeddedChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelRead, io.netty.channel.embedded.EmbeddedChannel.voidPromise
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.inboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture writeOneInbound(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.newPromise, io.netty.channel.embedded.EmbeddedChannel.writeOneInbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeOneInbound(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.checkOpen, io.netty.channel.embedded.EmbeddedChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelRead, io.netty.channel.embedded.EmbeddedChannel.checkException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.embedded.EmbeddedChannel flushInbound() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.voidPromise, io.netty.channel.embedded.EmbeddedChannel.flushInbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture flushInbound(boolean arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.checkOpen, io.netty.channel.embedded.EmbeddedChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelReadComplete, io.netty.channel.embedded.EmbeddedChannel.runPendingTasks, io.netty.channel.embedded.EmbeddedChannel.checkException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean writeOutbound(java.lang.Object[] arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.ensureOpen, io.netty.channel.embedded.EmbeddedChannel.isNotEmpty, io.netty.util.internal.RecyclableArrayList.newInstance, io.netty.channel.embedded.EmbeddedChannel.write, io.netty.util.internal.RecyclableArrayList.add и другие...
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.outboundMessages, io.netty.channel.embedded.EmbeddedChannel.recordExceptionListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture writeOneOutbound(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.newPromise, io.netty.channel.embedded.EmbeddedChannel.writeOneOutbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeOneOutbound(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.checkOpen, io.netty.channel.embedded.EmbeddedChannel.write, io.netty.channel.embedded.EmbeddedChannel.checkException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.embedded.EmbeddedChannel flushOutbound() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.checkOpen, io.netty.channel.embedded.EmbeddedChannel.flushOutbound0, io.netty.channel.embedded.EmbeddedChannel.voidPromise, io.netty.channel.embedded.EmbeddedChannel.checkException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void flushOutbound0() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.runPendingTasks, io.netty.channel.embedded.EmbeddedChannel.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean finish() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean finishAndReleaseAll() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean finish(boolean arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.close, io.netty.channel.embedded.EmbeddedChannel.checkException, io.netty.channel.embedded.EmbeddedChannel.isNotEmpty, io.netty.channel.embedded.EmbeddedChannel.releaseAll
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.inboundMessages, io.netty.channel.embedded.EmbeddedChannel.outboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean releaseInbound() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.releaseAll
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.inboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean releaseOutbound() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.releaseAll
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.outboundMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean releaseAll(java.util.Queue arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.isNotEmpty, java.util.Queue.poll, io.netty.util.ReferenceCountUtil.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void finishPendingTasks(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.runPendingTasks, io.netty.channel.embedded.EmbeddedEventLoop.cancelScheduledTasks
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.newPromise, io.netty.channel.embedded.EmbeddedChannel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture disconnect() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.newPromise, io.netty.channel.embedded.EmbeddedChannel.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.runPendingTasks, io.netty.channel.AbstractChannel.close, io.netty.channel.embedded.EmbeddedChannel.finishPendingTasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture disconnect(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.AbstractChannel.disconnect, io.netty.channel.ChannelMetadata.hasDisconnect, io.netty.channel.embedded.EmbeddedChannel.finishPendingTasks
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.metadata
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isNotEmpty(java.util.Queue arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Queue.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object poll(java.util.Queue arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Queue.poll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void runPendingTasks() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.embedded.EmbeddedEventLoop.runTasks, io.netty.channel.embedded.EmbeddedChannel.recordException, io.netty.channel.embedded.EmbeddedEventLoop.runScheduledTasks
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long runScheduledPendingTasks() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.embedded.EmbeddedEventLoop.runScheduledTasks, io.netty.channel.embedded.EmbeddedChannel.recordException, io.netty.channel.embedded.EmbeddedEventLoop.nextScheduledTask
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.loop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void recordException(io.netty.channel.ChannelFuture arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.cause, io.netty.channel.embedded.EmbeddedChannel.recordException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recordException(java.lang.Throwable arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "More than one exception was ra..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.lastException, io.netty.channel.embedded.EmbeddedChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture checkException(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.ChannelPromise.isVoid, io.netty.util.internal.PlatformDependent.throwException, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.lastException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void checkException() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.voidPromise, io.netty.channel.embedded.EmbeddedChannel.checkException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean checkOpen(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.isOpen, java.nio.channels.ClosedChannelException.<init>, io.netty.channel.embedded.EmbeddedChannel.recordException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void ensureOpen() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.checkOpen, io.netty.channel.embedded.EmbeddedChannel.checkException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.isActive
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.LOCAL_ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.isActive
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.REMOTE_ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doRegister() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel$State.ACTIVE, io.netty.channel.embedded.EmbeddedChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.ChannelMetadata.hasDisconnect, io.netty.channel.embedded.EmbeddedChannel.doClose
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel.metadata
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel$State.CLOSED, io.netty.channel.embedded.EmbeddedChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel$EmbeddedUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel$Unsafe unsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannel.unsafe
        // Доступ к полям: io.netty.channel.embedded.EmbeddedChannel$EmbeddedUnsafe.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.util.ReferenceCountUtil.retain, io.netty.channel.embedded.EmbeddedChannel.handleOutboundMessage, io.netty.channel.ChannelOutboundBuffer.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.outboundMessages, java.util.Queue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleInboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.inboundMessages, java.util.Queue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.channel.embedded.EmbeddedChannel arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.recordException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.embedded.EmbeddedChannel arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.recordException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
