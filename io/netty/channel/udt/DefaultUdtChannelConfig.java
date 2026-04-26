package io.netty.channel.udt;

// Декомпилировано с демаппингом из: io/netty/channel/udt/DefaultUdtChannelConfig.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultUdtChannelConfig extends io.netty.channel.DefaultChannelConfig implements io.netty.channel.udt.UdtChannelConfig {

    // ========== ПОЛЯ ==========
    private static final int field196 = 1024;
    private static final int field47 = 1048576;
    private volatile int protocolReceiveBufferSize;
    private volatile int protocolSendBufferSize;
    private volatile int systemReceiveBufferSize;
    private volatile int systemSendBufferSize;
    private volatile int allocatorReceiveBufferSize;
    private volatile int allocatorSendBufferSize;
    private volatile int soLinger;
    private volatile boolean reuseAddress;

    // ========== МЕТОДЫ ==========

    public DefaultUdtChannelConfig(io.netty.channel.udt.UdtChannel arg0, com.barchart.udt.nio.ChannelUDT arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 31
        // Числовые константы: 10485760, 10485760, 1048576, 1048576, 131072 и еще 1
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.<init>, io.netty.channel.udt.DefaultUdtChannelConfig.apply
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.protocolReceiveBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.protocolSendBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.systemReceiveBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.systemSendBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.allocatorReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void apply(com.barchart.udt.nio.ChannelUDT arg0) throws java.io.IOException {
        // Байткод инструкций: 51
        // Вызовы методов: com.barchart.udt.nio.ChannelUDT.socketUDT, io.netty.channel.udt.DefaultUdtChannelConfig.isReuseAddress, com.barchart.udt.SocketUDT.setReuseAddress, io.netty.channel.udt.DefaultUdtChannelConfig.getSendBufferSize, com.barchart.udt.SocketUDT.setSendBufferSize и другие...
        // Доступ к полям: com.barchart.udt.OptionUDT.Protocol_Receive_Buffer_Size, com.barchart.udt.OptionUDT.Protocol_Send_Buffer_Size, com.barchart.udt.OptionUDT.System_Receive_Buffer_Size, com.barchart.udt.OptionUDT.System_Send_Buffer_Size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getProtocolReceiveBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.protocolReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object getOption(io.netty.channel.ChannelOption arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.getProtocolReceiveBufferSize, java.lang.Integer.valueOf, io.netty.channel.udt.DefaultUdtChannelConfig.getProtocolSendBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.getSystemReceiveBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.getSystemSendBufferSize и другие...
        // Доступ к полям: io.netty.channel.udt.UdtChannelOption.PROTOCOL_RECEIVE_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.PROTOCOL_SEND_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.SYSTEM_RECEIVE_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.SYSTEM_SEND_BUFFER_SIZE, io.netty.channel.ChannelOption.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getOptions() {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.getOptions, io.netty.channel.udt.DefaultUdtChannelConfig.getOptions
        // Доступ к полям: io.netty.channel.udt.UdtChannelOption.PROTOCOL_RECEIVE_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.PROTOCOL_SEND_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.SYSTEM_RECEIVE_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.SYSTEM_SEND_BUFFER_SIZE, io.netty.channel.ChannelOption.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReceiveBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.allocatorReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSendBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.allocatorSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSoLinger() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.soLinger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isReuseAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.reuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.udt.UdtChannelConfig setProtocolReceiveBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.protocolReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 100
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.validate, java.lang.Integer.intValue, io.netty.channel.udt.DefaultUdtChannelConfig.setProtocolReceiveBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.setProtocolSendBufferSize, io.netty.channel.udt.DefaultUdtChannelConfig.setSystemReceiveBufferSize и другие...
        // Доступ к полям: io.netty.channel.udt.UdtChannelOption.PROTOCOL_RECEIVE_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.PROTOCOL_SEND_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.SYSTEM_RECEIVE_BUFFER_SIZE, io.netty.channel.udt.UdtChannelOption.SYSTEM_SEND_BUFFER_SIZE, io.netty.channel.ChannelOption.SO_RCVBUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.udt.UdtChannelConfig setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.allocatorReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setReuseAddress(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.reuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setSendBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.allocatorSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setSoLinger(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.soLinger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSystemReceiveBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.systemReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.udt.UdtChannelConfig setSystemSendBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.systemReceiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getProtocolSendBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.protocolSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.udt.UdtChannelConfig setProtocolSendBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.protocolSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setSystemReceiveBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.systemSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSystemSendBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.udt.DefaultUdtChannelConfig.systemSendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.udt.UdtChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.udt.UdtChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMessageSizeEstimator(io.netty.channel.MessageSizeEstimator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setMessageSizeEstimator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferWaterMark(io.netty.channel.WriteBufferWaterMark arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setWriteBufferWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferLowWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setWriteBufferLowWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteBufferHighWaterMark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setWriteBufferHighWaterMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoClose(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setAutoClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAutoRead(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setAutoRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setRecvByteBufAllocator(io.netty.channel.RecvByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setRecvByteBufAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setAllocator(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setWriteSpinCount(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setWriteSpinCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setMaxMessagesPerRead(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setMaxMessagesPerRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig setConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.udt.DefaultUdtChannelConfig.setConnectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
