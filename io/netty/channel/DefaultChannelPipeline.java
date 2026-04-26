package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultChannelPipeline.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultChannelPipeline implements io.netty.channel.ChannelPipeline {

    // ========== ПОЛЯ ==========
    static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.String HEAD_NAME;
    private static final java.lang.String TAIL_NAME;
    private static final io.netty.util.concurrent.FastThreadLocal nameCaches;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater ESTIMATOR;
    final io.netty.channel.AbstractChannelHandlerContext head;
    final io.netty.channel.AbstractChannelHandlerContext tail;
    private final io.netty.channel.Channel channel;
    private final io.netty.channel.ChannelFuture succeededFuture;
    private final io.netty.channel.VoidChannelPromise voidPromise;
    private final boolean touch;
    private java.util.Map childExecutors;
    private volatile io.netty.channel.MessageSizeEstimator$Handle estimatorHandle;
    private boolean firstRegistration;
    private io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback pendingHandlerCallbackHead;
    private boolean registered;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected DefaultChannelPipeline(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.ResourceLeakDetector.isEnabled, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.SucceededChannelFuture.<init>, io.netty.channel.VoidChannelPromise.<init> и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.touch, io.netty.channel.DefaultChannelPipeline.firstRegistration, io.netty.channel.DefaultChannelPipeline.channel, io.netty.channel.DefaultChannelPipeline.succeededFuture, io.netty.channel.DefaultChannelPipeline.voidPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final io.netty.channel.MessageSizeEstimator$Handle estimatorHandle() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getMessageSizeEstimator, io.netty.channel.MessageSizeEstimator.newHandle, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.estimatorHandle, io.netty.channel.DefaultChannelPipeline.channel, io.netty.channel.DefaultChannelPipeline.ESTIMATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.lang.Object touch(java.lang.Object arg0, io.netty.channel.AbstractChannelHandlerContext arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.ReferenceCountUtil.touch
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.AbstractChannelHandlerContext newContext(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.childExecutor, io.netty.channel.DefaultChannelHandlerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.concurrent.EventExecutor childExecutor(io.netty.util.concurrent.EventExecutorGroup arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.getOption, java.lang.Boolean.booleanValue, io.netty.util.concurrent.EventExecutorGroup.next, java.util.IdentityHashMap.<init> и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel, io.netty.channel.ChannelOption.SINGLE_EVENTEXECUTOR_PER_GROUP, io.netty.channel.DefaultChannelPipeline.childExecutors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.Channel channel() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addFirst(java.lang.String arg0, io.netty.channel.ChannelHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addFirst(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.checkMultiplicity, io.netty.channel.DefaultChannelPipeline.filterName, io.netty.channel.DefaultChannelPipeline.newContext, io.netty.channel.DefaultChannelPipeline.addFirst0, io.netty.channel.AbstractChannelHandlerContext.setAddPending и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addFirst0(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.AbstractChannelHandlerContext.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelPipeline addLast(java.lang.String arg0, io.netty.channel.ChannelHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addLast(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.checkMultiplicity, io.netty.channel.DefaultChannelPipeline.filterName, io.netty.channel.DefaultChannelPipeline.newContext, io.netty.channel.DefaultChannelPipeline.addLast0, io.netty.channel.AbstractChannelHandlerContext.setAddPending и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addLast0(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelPipeline addBefore(java.lang.String arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addBefore(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, java.lang.String arg2, io.netty.channel.ChannelHandler arg3) {
        // Байткод инструкций: 78
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.checkMultiplicity, io.netty.channel.DefaultChannelPipeline.filterName, io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.newContext, io.netty.channel.DefaultChannelPipeline.addBefore0 и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addBefore0(io.netty.channel.AbstractChannelHandlerContext arg0, io.netty.channel.AbstractChannelHandlerContext arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String filterName(java.lang.String arg0, io.netty.channel.ChannelHandler arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.generateName, io.netty.channel.DefaultChannelPipeline.checkDuplicateName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addAfter(java.lang.String arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addAfter(io.netty.util.concurrent.EventExecutorGroup arg0, java.lang.String arg1, java.lang.String arg2, io.netty.channel.ChannelHandler arg3) {
        // Байткод инструкций: 78
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.checkMultiplicity, io.netty.channel.DefaultChannelPipeline.filterName, io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.newContext, io.netty.channel.DefaultChannelPipeline.addAfter0 и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addAfter0(io.netty.channel.AbstractChannelHandlerContext arg0, io.netty.channel.AbstractChannelHandlerContext arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelPipeline addFirst(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addFirst(io.netty.channel.ChannelHandler[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addFirst(io.netty.util.concurrent.EventExecutorGroup arg0, io.netty.channel.ChannelHandler[] arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "handlers"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.DefaultChannelPipeline.addFirst и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addLast(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addLast(io.netty.channel.ChannelHandler[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline addLast(io.netty.util.concurrent.EventExecutorGroup arg0, io.netty.channel.ChannelHandler[] arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "handlers"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.DefaultChannelPipeline.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String generateName(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, java.lang.Object.getClass, java.util.Map.get, io.netty.channel.DefaultChannelPipeline.generateName0, java.util.Map.put и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.nameCaches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String generateName0(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "#0"
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline remove(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler remove(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.remove, io.netty.channel.AbstractChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler remove(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.remove, io.netty.channel.AbstractChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler removeIfExists(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, io.netty.channel.DefaultChannelPipeline.removeIfExists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler removeIfExists(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, io.netty.channel.DefaultChannelPipeline.removeIfExists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler removeIfExists(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, io.netty.channel.DefaultChannelPipeline.removeIfExists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelHandler removeIfExists(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.remove, io.netty.channel.AbstractChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.AbstractChannelHandlerContext remove(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.DefaultChannelPipeline.remove0, io.netty.channel.DefaultChannelPipeline.callHandlerCallbackLater, io.netty.channel.AbstractChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.$assertionsDisabled, io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.DefaultChannelPipeline.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void remove0(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelHandler removeFirst() {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.NoSuchElementException.<init>, io.netty.channel.DefaultChannelPipeline.remove, io.netty.channel.AbstractChannelHandlerContext.handler
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler removeLast() {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.NoSuchElementException.<init>, io.netty.channel.DefaultChannelPipeline.remove, io.netty.channel.AbstractChannelHandlerContext.handler
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.AbstractChannelHandlerContext.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline replace(io.netty.channel.ChannelHandler arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler replace(java.lang.String arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler replace(java.lang.Class arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.getContextOrDie, io.netty.channel.DefaultChannelPipeline.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelHandler replace(io.netty.channel.AbstractChannelHandlerContext arg0, java.lang.String arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 112
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.DefaultChannelPipeline.checkMultiplicity, io.netty.channel.DefaultChannelPipeline.generateName, io.netty.channel.AbstractChannelHandlerContext.name, java.lang.String.equals и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.$assertionsDisabled, io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.AbstractChannelHandlerContext.executor, io.netty.channel.DefaultChannelPipeline.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void replace0(io.netty.channel.AbstractChannelHandlerContext arg0, io.netty.channel.AbstractChannelHandlerContext arg1) {
        // Байткод инструкций: 25
        // Доступ к полям: io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkMultiplicity(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 32
        // Строковые константы: " is not a @Sharable handler, s..."
        // Вызовы методов: io.netty.channel.ChannelHandlerAdapter.isSharable, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.channel.ChannelHandlerAdapter.added
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void callHandlerAdded0(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "Failed to remove a handler: ", ".handlerAdded() has thrown an ...", ".handlerAdded() has thrown an ..."
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.setAddComplete, io.netty.channel.AbstractChannelHandlerContext.handler, io.netty.channel.ChannelHandler.handlerAdded, io.netty.channel.DefaultChannelPipeline.remove0, io.netty.channel.ChannelHandler.handlerRemoved и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void callHandlerRemoved0(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 39
        // Строковые константы: ".handlerRemoved() has thrown a..."
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.handler, io.netty.channel.ChannelHandler.handlerRemoved, io.netty.channel.AbstractChannelHandlerContext.setRemoved, java.lang.StringBuilder.<init>, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void invokeHandlerAddedIfNeeded() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.DefaultChannelPipeline.callHandlerAddedForAllHandlers
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.$assertionsDisabled, io.netty.channel.DefaultChannelPipeline.channel, io.netty.channel.DefaultChannelPipeline.firstRegistration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelHandler first() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.firstContext, io.netty.channel.ChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandlerContext firstContext() {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler last() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.handler
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandlerContext lastContext() {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler get(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, io.netty.channel.ChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandler get(java.lang.Class arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, io.netty.channel.ChannelHandlerContext.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandlerContext context(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "name"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.DefaultChannelPipeline.context0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandlerContext context(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "handler"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.AbstractChannelHandlerContext.handler
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelHandlerContext context(java.lang.Class arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "handlerType"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.AbstractChannelHandlerContext.handler, java.lang.Object.getClass, java.lang.Class.isAssignableFrom
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List names() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.ArrayList.<init>, io.netty.channel.AbstractChannelHandlerContext.name, java.util.List.add
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Map toMap() {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.LinkedHashMap.<init>, io.netty.channel.AbstractChannelHandlerContext.name, io.netty.channel.AbstractChannelHandlerContext.handler, java.util.Map.put
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.toMap, java.util.Map.entrySet, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 58
        // Строковые константы: " = ", ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.channel.AbstractChannelHandlerContext.name, io.netty.channel.AbstractChannelHandlerContext.handler и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireChannelRegistered() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelRegistered
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireChannelUnregistered() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelUnregistered
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void destroy() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.destroyUp
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void destroyUp(io.netty.channel.AbstractChannelHandlerContext arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Thread.currentThread, io.netty.channel.DefaultChannelPipeline.destroyDown, io.netty.channel.AbstractChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.channel.DefaultChannelPipeline$8.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail, io.netty.channel.AbstractChannelHandlerContext.prev, io.netty.channel.AbstractChannelHandlerContext.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void destroyDown(java.lang.Thread arg0, io.netty.channel.AbstractChannelHandlerContext arg1, boolean arg2) {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.channel.DefaultChannelPipeline.remove0, io.netty.channel.DefaultChannelPipeline.callHandlerRemoved0, io.netty.channel.DefaultChannelPipeline$9.<init> и другие...
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelPipeline fireChannelActive() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelActive
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireChannelInactive() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelInactive
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireExceptionCaught(java.lang.Throwable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeExceptionCaught
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireUserEventTriggered(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeUserEventTriggered
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireChannelRead(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelRead
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireChannelReadComplete() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelReadComplete
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline fireChannelWritabilityChanged() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.invokeChannelWritabilityChanged
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.bind
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.connect
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.connect
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture disconnect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.disconnect
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.close
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture deregister() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.deregister
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline flush() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.flush
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.bind
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.connect
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.connect
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture disconnect(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.disconnect
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.close
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture deregister(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.deregister
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPipeline read() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.read
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture write(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.write
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.write
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.writeAndFlush
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.writeAndFlush
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPromise newPromise() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPromise.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelProgressivePromise newProgressivePromise() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelProgressivePromise.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture newSucceededFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.succeededFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture newFailedFuture(java.lang.Throwable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.FailedChannelFuture.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPromise voidPromise() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.voidPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkDuplicateName(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Duplicate handler name: "
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context0, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.AbstractChannelHandlerContext context0(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.AbstractChannelHandlerContext.name, java.lang.String.equals
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.head, io.netty.channel.AbstractChannelHandlerContext.next, io.netty.channel.DefaultChannelPipeline.tail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.AbstractChannelHandlerContext getContextOrDie(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.AbstractChannelHandlerContext getContextOrDie(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, java.lang.Object.getClass, java.lang.Class.getName, java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.AbstractChannelHandlerContext getContextOrDie(java.lang.Class arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.context, java.lang.Class.getName, java.util.NoSuchElementException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void callHandlerAddedForAllHandlers() {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback.execute
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.$assertionsDisabled, io.netty.channel.DefaultChannelPipeline.registered, io.netty.channel.DefaultChannelPipeline.pendingHandlerCallbackHead, io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void callHandlerCallbackLater(io.netty.channel.AbstractChannelHandlerContext arg0, boolean arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.DefaultChannelPipeline$PendingHandlerAddedTask.<init>, io.netty.channel.DefaultChannelPipeline$PendingHandlerRemovedTask.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.$assertionsDisabled, io.netty.channel.DefaultChannelPipeline.registered, io.netty.channel.DefaultChannelPipeline.pendingHandlerCallbackHead, io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledInboundException(java.lang.Throwable arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "An exceptionCaught() event was..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.warn, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledInboundChannelActive() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledInboundChannelInactive() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledInboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Discarded inbound message {} t..."
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.debug, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledInboundChannelReadComplete() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledInboundUserEventTriggered(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.ReferenceCountUtil.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onUnhandledChannelWritabilityChanged() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void incrementPendingOutboundBytes(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.incrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decrementPendingOutboundBytes(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.Channel.unsafe, io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.decrementPendingOutboundBytes
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelWritabilityChanged() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelWritabilityChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelReadComplete() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelRead(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireUserEventTriggered(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireUserEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireExceptionCaught(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireExceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelInactive() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelActive() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelUnregistered() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelUnregistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInboundInvoker fireChannelRegistered() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.fireChannelRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelOutboundInvoker flush() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelOutboundInvoker read() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.DefaultChannelPipeline arg0, io.netty.channel.AbstractChannelHandlerContext arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.callHandlerAdded0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.DefaultChannelPipeline arg0, io.netty.channel.AbstractChannelHandlerContext arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.callHandlerRemoved0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.DefaultChannelPipeline arg0, io.netty.channel.AbstractChannelHandlerContext arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.destroyUp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.channel.DefaultChannelPipeline arg0, java.lang.Thread arg1, io.netty.channel.AbstractChannelHandlerContext arg2, boolean arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.destroyDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.TAIL_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.HEAD_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.Channel access$600(io.netty.channel.DefaultChannelPipeline arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelPipeline.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$700(io.netty.channel.DefaultChannelPipeline arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.destroy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$800(io.netty.channel.AbstractChannelHandlerContext arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.remove0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
