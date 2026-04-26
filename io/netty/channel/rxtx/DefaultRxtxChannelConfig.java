package io.netty.channel.rxtx;

// Декомпилировано с демаппингом из: io/netty/channel/rxtx/DefaultRxtxChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultRxtxChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.rxtx.RxtxChannelConfig {

    // ========== ПОЛЯ ==========
    private volatile int baudrate;
    private volatile boolean dtr;
    private volatile boolean rts;
    private volatile io.netty.channel.rxtx.RxtxChannelConfig$Stopbits stopbits;
    private volatile io.netty.channel.rxtx.RxtxChannelConfig$Databits databits;
    private volatile io.netty.channel.rxtx.RxtxChannelConfig$Paritybit paritybit;
    private volatile int waitTime;
    private volatile int readTimeout;

    // ========== МЕТОДЫ ==========

    DefaultRxtxChannelConfig(io.netty.channel.rxtx.RxtxChannel arg0) {
        // Байткод инструкций: 27
        // Числовые константы: 115200
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, io.netty.channel.rxtx.DefaultRxtxChannelConfig.getAllocator, io.netty.channel.PreferHeapByteBufAllocator.<init>, io.netty.channel.rxtx.DefaultRxtxChannelConfig.setAllocator
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.baudrate, io.netty.channel.rxtx.RxtxChannelConfig$Stopbits.STOPBITS_1, io.netty.channel.rxtx.DefaultRxtxChannelConfig.stopbits, io.netty.channel.rxtx.RxtxChannelConfig$Databits.DATABITS_8, io.netty.channel.rxtx.DefaultRxtxChannelConfig.databits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.rxtx.DefaultRxtxChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannelOption.BAUD_RATE, io.netty.channel.rxtx.RxtxChannelOption.DTR, io.netty.channel.rxtx.RxtxChannelOption.RTS, io.netty.channel.rxtx.RxtxChannelOption.STOP_BITS, io.netty.channel.rxtx.RxtxChannelOption.DATA_BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.getBaudrate, java.lang.Integer.valueOf, io.netty.channel.rxtx.DefaultRxtxChannelConfig.isDtr, java.lang.Boolean.valueOf, io.netty.channel.rxtx.DefaultRxtxChannelConfig.isRts и другие...
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannelOption.BAUD_RATE, io.netty.channel.rxtx.RxtxChannelOption.DTR, io.netty.channel.rxtx.RxtxChannelOption.RTS, io.netty.channel.rxtx.RxtxChannelOption.STOP_BITS, io.netty.channel.rxtx.RxtxChannelOption.DATA_BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.rxtx.DefaultRxtxChannelConfig.setBaudrate, java.lang.Boolean.booleanValue, io.netty.channel.rxtx.DefaultRxtxChannelConfig.setDtr и другие...
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannelOption.BAUD_RATE, io.netty.channel.rxtx.RxtxChannelOption.DTR, io.netty.channel.rxtx.RxtxChannelOption.RTS, io.netty.channel.rxtx.RxtxChannelOption.STOP_BITS, io.netty.channel.rxtx.RxtxChannelOption.DATA_BITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setBaudrate(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.baudrate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setStopbits(io.netty.channel.rxtx.RxtxChannelConfig$Stopbits arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.stopbits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setDatabits(io.netty.channel.rxtx.RxtxChannelConfig$Databits arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.databits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setParitybit(io.netty.channel.rxtx.RxtxChannelConfig$Paritybit arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.paritybit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBaudrate() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.baudrate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig$Stopbits getStopbits() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.stopbits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig$Databits getDatabits() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.databits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig$Paritybit getParitybit() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.paritybit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDtr() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.dtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setDtr(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.dtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRts() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.rts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setRts(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.rts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getWaitTimeMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.waitTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setWaitTimeMillis(int arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Wait time must be >= 0"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.waitTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setReadTimeout(int arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "readTime must be >= 0"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.readTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReadTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.DefaultRxtxChannelConfig.readTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.rxtx.DefaultRxtxChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
