package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/DefaultChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultChannelConfig implements io.netty.channel.ChannelConfig {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.MessageSizeEstimator DEFAULT_MSG_SIZE_ESTIMATOR;
    private static final int DEFAULT_CONNECT_TIMEOUT = 30000;
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater AUTOREAD_UPDATER;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater WATERMARK_UPDATER;
    protected final io.netty.channel.Channel channel;
    private volatile io.netty.buffer.ByteBufAllocator allocator;
    private volatile io.netty.channel.RecvByteBufAllocator rcvBufAllocator;
    private volatile io.netty.channel.MessageSizeEstimator msgSizeEstimator;
    private volatile int connectTimeoutMillis;
    private volatile int writeSpinCount;
    private volatile int autoRead;
    private volatile boolean autoClose;
    private volatile io.netty.channel.WriteBufferWaterMark writeBufferWaterMark;
    private volatile boolean pinEventExecutor;

    // ========== МЕТОДЫ ==========

    public DefaultChannelConfig(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AdaptiveRecvByteBufAllocator.<init>, io.netty.channel.DefaultChannelConfig.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DefaultChannelConfig(io.netty.channel.Channel arg0, io.netty.channel.RecvByteBufAllocator arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.Channel.metadata, io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // Доступ к полям: io.netty.buffer.ByteBufAllocator.DEFAULT, io.netty.channel.DefaultChannelConfig.allocator, io.netty.channel.DefaultChannelConfig.DEFAULT_MSG_SIZE_ESTIMATOR, io.netty.channel.DefaultChannelConfig.msgSizeEstimator, io.netty.channel.DefaultChannelConfig.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.CONNECT_TIMEOUT_MILLIS, io.netty.channel.ChannelOption.MAX_MESSAGES_PER_READ, io.netty.channel.ChannelOption.WRITE_SPIN_COUNT, io.netty.channel.ChannelOption.ALLOCATOR, io.netty.channel.ChannelOption.AUTO_READ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map getOptions(java.util.Map arg0, io.netty.channel.ChannelOption[] arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.IdentityHashMap.<init>, io.netty.channel.DefaultChannelConfig.getOption, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOptions(java.util.Map arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "options"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "option"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.DefaultChannelConfig.getConnectTimeoutMillis, java.lang.Integer.valueOf, io.netty.channel.DefaultChannelConfig.getMaxMessagesPerRead, io.netty.channel.DefaultChannelConfig.getWriteSpinCount и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.CONNECT_TIMEOUT_MILLIS, io.netty.channel.ChannelOption.MAX_MESSAGES_PER_READ, io.netty.channel.ChannelOption.WRITE_SPIN_COUNT, io.netty.channel.ChannelOption.ALLOCATOR, io.netty.channel.ChannelOption.RCVBUF_ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 137
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis, io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead, io.netty.channel.DefaultChannelConfig.setWriteSpinCount и другие...
        // Доступ к полям: io.netty.channel.ChannelOption.CONNECT_TIMEOUT_MILLIS, io.netty.channel.ChannelOption.MAX_MESSAGES_PER_READ, io.netty.channel.ChannelOption.WRITE_SPIN_COUNT, io.netty.channel.ChannelOption.ALLOCATOR, io.netty.channel.ChannelOption.RCVBUF_ALLOCATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void validate(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "option"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.ChannelOption.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getConnectTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "connectTimeoutMillis: %d (expe..."
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxMessagesPerRead() {
        // Байткод инструкций: 17
        // Строковые константы: "getRecvByteBufAllocator() must..."
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getRecvByteBufAllocator, io.netty.channel.MaxMessagesRecvByteBufAllocator.maxMessagesPerRead, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "getRecvByteBufAllocator() must..."
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getRecvByteBufAllocator, io.netty.channel.MaxMessagesRecvByteBufAllocator.maxMessagesPerRead, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getWriteSpinCount() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "writeSpinCount must be a posit..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator getAllocator() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "allocator"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.allocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.RecvByteBufAllocator getRecvByteBufAllocator() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.rcvBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "allocator"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.rcvBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0, io.netty.channel.ChannelMetadata arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "allocator"
        // Вызовы методов: io.netty.channel.ChannelMetadata.defaultMaxMessagesPerRead, io.netty.channel.MaxMessagesRecvByteBufAllocator.maxMessagesPerRead, java.lang.NullPointerException.<init>, io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAutoRead() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.autoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.concurrent.atomic.AtomicIntegerFieldUpdater.getAndSet, io.netty.channel.Channel.read, io.netty.channel.DefaultChannelConfig.autoReadCleared
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.AUTOREAD_UPDATER, io.netty.channel.DefaultChannelConfig.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void autoReadCleared() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAutoClose() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.autoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.autoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getWriteBufferHighWaterMark() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.WriteBufferWaterMark.high
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "writeBufferHighWaterMark must ...", "writeBufferHighWaterMark canno...", "): "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.channel.WriteBufferWaterMark.low, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeBufferWaterMark, io.netty.channel.DefaultChannelConfig.WATERMARK_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getWriteBufferLowWaterMark() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.WriteBufferWaterMark.low
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "writeBufferLowWaterMark must b...", "writeBufferLowWaterMark cannot...", "): "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.channel.WriteBufferWaterMark.high, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeBufferWaterMark, io.netty.channel.DefaultChannelConfig.WATERMARK_UPDATER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "writeBufferWaterMark"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.WriteBufferWaterMark getWriteBufferWaterMark() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.writeBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.MessageSizeEstimator getMessageSizeEstimator() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.msgSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "estimator"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.msgSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelConfig setPinEventExecutorPerGroup(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.pinEventExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean getPinEventExecutorPerGroup() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.DefaultChannelConfig.pinEventExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
