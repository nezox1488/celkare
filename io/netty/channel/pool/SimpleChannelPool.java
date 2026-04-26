package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/SimpleChannelPool.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SimpleChannelPool implements io.netty.channel.pool.ChannelPool {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.AttributeKey POOL_KEY;
    private static final java.lang.IllegalStateException FULL_EXCEPTION;
    private final java.util.Deque deque;
    private final io.netty.channel.pool.ChannelPoolHandler handler;
    private final io.netty.channel.pool.ChannelHealthChecker healthCheck;
    private final io.netty.bootstrap.Bootstrap bootstrap;
    private final boolean releaseHealthCheck;
    private final boolean lastRecentUsed;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SimpleChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.<init>
        // Доступ к полям: io.netty.channel.pool.ChannelHealthChecker.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, io.netty.channel.pool.ChannelHealthChecker arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, io.netty.channel.pool.ChannelHealthChecker arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleChannelPool(io.netty.bootstrap.Bootstrap arg0, io.netty.channel.pool.ChannelPoolHandler arg1, io.netty.channel.pool.ChannelHealthChecker arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 40
        // Строковые константы: "handler", "healthCheck", "bootstrap"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.PlatformDependent.newConcurrentDeque, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.bootstrap.Bootstrap.clone, io.netty.channel.pool.SimpleChannelPool$1.<init>
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.deque, io.netty.channel.pool.SimpleChannelPool.handler, io.netty.channel.pool.SimpleChannelPool.healthCheck, io.netty.channel.pool.SimpleChannelPool.releaseHealthCheck, io.netty.channel.pool.SimpleChannelPool.bootstrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.bootstrap.Bootstrap bootstrap() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.bootstrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.pool.ChannelPoolHandler handler() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.pool.ChannelHealthChecker healthChecker() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.healthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean releaseHealthCheck() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.releaseHealthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final io.netty.util.concurrent.Future acquire() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.bootstrap.Bootstrap.config, io.netty.bootstrap.BootstrapConfig.group, io.netty.channel.EventLoopGroup.next, io.netty.channel.EventLoop.newPromise, io.netty.channel.pool.SimpleChannelPool.acquire
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.bootstrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future acquire(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.pool.SimpleChannelPool.acquireHealthyFromPoolOrNew
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.util.concurrent.Future acquireHealthyFromPoolOrNew(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.pollChannel, io.netty.bootstrap.Bootstrap.clone, io.netty.bootstrap.Bootstrap.attr, io.netty.channel.pool.SimpleChannelPool.connectChannel, io.netty.channel.ChannelFuture.isDone и другие...
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.bootstrap, io.netty.channel.pool.SimpleChannelPool.POOL_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void notifyConnect(io.netty.channel.ChannelFuture arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.channel, io.netty.util.concurrent.Promise.trySuccess, io.netty.channel.pool.SimpleChannelPool.release, io.netty.channel.ChannelFuture.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doHealthCheck(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.pool.ChannelHealthChecker.isHealthy, io.netty.util.concurrent.Future.isDone
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.$assertionsDisabled, io.netty.channel.pool.SimpleChannelPool.healthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyHealthCheck(io.netty.util.concurrent.Future arg0, io.netty.channel.Channel arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.getNow и другие...
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.$assertionsDisabled, io.netty.channel.pool.SimpleChannelPool.POOL_KEY, io.netty.channel.pool.SimpleChannelPool.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.ChannelFuture connectChannel(io.netty.bootstrap.Bootstrap arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.Bootstrap.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.util.concurrent.Future release(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.newPromise, io.netty.channel.pool.SimpleChannelPool.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future release(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "channel", "promise"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.pool.SimpleChannelPool.doReleaseChannel, io.netty.channel.pool.SimpleChannelPool$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doReleaseChannel(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "Channel ", " was not acquired from this Ch..."
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.Channel.attr, io.netty.util.Attribute.getAndSet и другие...
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.$assertionsDisabled, io.netty.channel.pool.SimpleChannelPool.POOL_KEY, io.netty.channel.pool.SimpleChannelPool.releaseHealthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doHealthCheckOnRelease(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.pool.ChannelHealthChecker.isHealthy, io.netty.util.concurrent.Future.isDone, io.netty.channel.pool.SimpleChannelPool.releaseAndOfferIfHealthy, io.netty.channel.pool.SimpleChannelPool$6.<init>, io.netty.util.concurrent.Future.addListener
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.healthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseAndOfferIfHealthy(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1, io.netty.util.concurrent.Future arg2) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.util.concurrent.Future.getNow, java.lang.Boolean.booleanValue, io.netty.channel.pool.SimpleChannelPool.releaseAndOffer, io.netty.channel.pool.ChannelPoolHandler.channelReleased, io.netty.util.concurrent.Promise.setSuccess
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseAndOffer(io.netty.channel.Channel arg0, io.netty.util.concurrent.Promise arg1) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.offerChannel, io.netty.channel.pool.ChannelPoolHandler.channelReleased, io.netty.util.concurrent.Promise.setSuccess, io.netty.channel.pool.SimpleChannelPool.closeAndFail
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.handler, io.netty.channel.pool.SimpleChannelPool.FULL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void closeChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.Channel.attr, io.netty.util.Attribute.getAndSet, io.netty.channel.Channel.close
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.POOL_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void closeAndFail(io.netty.channel.Channel arg0, java.lang.Throwable arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.closeChannel, io.netty.util.concurrent.Promise.tryFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.Channel pollChannel() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Deque.pollLast, java.util.Deque.pollFirst
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.lastRecentUsed, io.netty.channel.pool.SimpleChannelPool.deque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean offerChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Deque.offer
        // Доступ к полям: io.netty.channel.pool.SimpleChannelPool.deque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.pollChannel, io.netty.channel.Channel.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(io.netty.channel.pool.SimpleChannelPool arg0, io.netty.channel.ChannelFuture arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.notifyConnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.pool.SimpleChannelPool arg0, io.netty.channel.Channel arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.doHealthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.pool.SimpleChannelPool arg0, io.netty.util.concurrent.Future arg1, io.netty.channel.Channel arg2, io.netty.util.concurrent.Promise arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.notifyHealthCheck
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.channel.pool.SimpleChannelPool arg0, io.netty.channel.Channel arg1, io.netty.util.concurrent.Promise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.doReleaseChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$400(io.netty.channel.pool.SimpleChannelPool arg0, io.netty.channel.Channel arg1, io.netty.util.concurrent.Promise arg2, io.netty.util.concurrent.Future arg3) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.pool.SimpleChannelPool.releaseAndOfferIfHealthy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
