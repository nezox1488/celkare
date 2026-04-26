package io.netty.channel.group;

// Декомпилировано с демаппингом из: io/netty/channel/group/DefaultChannelGroupFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultChannelGroupFuture extends io.netty.util.concurrent.DefaultPromise implements io.netty.channel.group.ChannelGroupFuture {

    // ========== ПОЛЯ ==========
    private final io.netty.channel.group.ChannelGroup group;
    private final java.util.Map futures;
    private int successCount;
    private int failureCount;
    private final io.netty.channel.ChannelFutureListener childListener;

    // ========== МЕТОДЫ ==========

    DefaultChannelGroupFuture(io.netty.channel.group.ChannelGroup arg0, java.util.Collection arg1, io.netty.util.concurrent.EventExecutor arg2) {
        // Байткод инструкций: 83
        // Строковые константы: "group", "futures"
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.<init>, io.netty.channel.group.DefaultChannelGroupFuture$1.<init>, java.lang.NullPointerException.<init>, java.util.LinkedHashMap.<init>, java.util.Collection.iterator и другие...
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.childListener, io.netty.channel.group.DefaultChannelGroupFuture.group, io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultChannelGroupFuture(io.netty.channel.group.ChannelGroup arg0, java.util.Map arg1, io.netty.util.concurrent.EventExecutor arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.<init>, io.netty.channel.group.DefaultChannelGroupFuture$1.<init>, java.util.Collections.unmodifiableMap, java.util.Map.values, java.util.Collection.iterator
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.childListener, io.netty.channel.group.DefaultChannelGroupFuture.group, io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.group.ChannelGroup group() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture find(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean isPartialSuccess() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.successCount, io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized boolean isPartialFailure() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.failureCount, io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture await() throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture awaitUninterruptibly() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.awaitUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture syncUninterruptibly() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupException cause() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setSuccess0() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setFailure0(io.netty.channel.group.ChannelGroupException arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.concurrent.DefaultPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.group.DefaultChannelGroupFuture setSuccess(java.lang.Void arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySuccess(java.lang.Void arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.group.DefaultChannelGroupFuture setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean tryFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void checkDeadLock() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.util.concurrent.BlockingOperationException.<init>
        // Доступ к полям: io.netty.util.concurrent.ImmediateEventExecutor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Promise syncUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise awaitUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.awaitUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise await() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable cause() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Promise setFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean trySuccess(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.trySuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.concurrent.Promise setSuccess(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.setSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future awaitUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.awaitUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future await() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future syncUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture sync() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.sync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture syncUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.syncUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture awaitUninterruptibly() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.awaitUninterruptibly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture await() throws java.lang.InterruptedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.removeListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.removeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.addListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.group.ChannelGroupFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$008(io.netty.channel.group.DefaultChannelGroupFuture arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.successCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$108(io.netty.channel.group.DefaultChannelGroupFuture arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.failureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(io.netty.channel.group.DefaultChannelGroupFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.successCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(io.netty.channel.group.DefaultChannelGroupFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.failureCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Map access$200(io.netty.channel.group.DefaultChannelGroupFuture arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.group.DefaultChannelGroupFuture.futures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(io.netty.channel.group.DefaultChannelGroupFuture arg0, io.netty.channel.group.ChannelGroupException arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.setFailure0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$400(io.netty.channel.group.DefaultChannelGroupFuture arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.group.DefaultChannelGroupFuture.setSuccess0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
