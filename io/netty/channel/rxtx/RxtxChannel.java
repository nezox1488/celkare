package io.netty.channel.rxtx;

// Декомпилировано с демаппингом из: io/netty/channel/rxtx/RxtxChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RxtxChannel extends io.netty.channel.oio.OioByteStreamChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.rxtx.RxtxDeviceAddress LOCAL_ADDRESS;
    private final io.netty.channel.rxtx.RxtxChannelConfig config;
    private boolean open;
    private io.netty.channel.rxtx.RxtxDeviceAddress deviceAddress;
    private gnu.io.SerialPort serialPort;

    // ========== МЕТОДЫ ==========

    public RxtxChannel() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.<init>, io.netty.channel.rxtx.DefaultRxtxChannelConfig.<init>
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.open, io.netty.channel.rxtx.RxtxChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.rxtx.RxtxChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel$RxtxUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.rxtx.RxtxDeviceAddress.value, gnu.io.CommPortIdentifier.getPortIdentifier, java.lang.Object.getClass, java.lang.Class.getName, gnu.io.CommPortIdentifier.open
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannelOption.READ_TIMEOUT, io.netty.channel.rxtx.RxtxChannel.deviceAddress, io.netty.channel.rxtx.RxtxChannel.serialPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doInit() throws java.lang.Exception {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.config, io.netty.channel.rxtx.RxtxChannelConfig.getOption, java.lang.Integer.intValue, io.netty.channel.rxtx.RxtxChannelConfig$Databits.value, io.netty.channel.rxtx.RxtxChannelConfig$Stopbits.value и другие...
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.serialPort, io.netty.channel.rxtx.RxtxChannelOption.BAUD_RATE, io.netty.channel.rxtx.RxtxChannelOption.DATA_BITS, io.netty.channel.rxtx.RxtxChannelOption.STOP_BITS, io.netty.channel.rxtx.RxtxChannelOption.PARITY_BIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.rxtx.RxtxDeviceAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.rxtx.RxtxDeviceAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.rxtx.RxtxDeviceAddress localAddress0() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.LOCAL_ADDRESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.rxtx.RxtxDeviceAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.deviceAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.doClose, gnu.io.SerialPort.removeEventListener, gnu.io.SerialPort.close
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.open, io.netty.channel.rxtx.RxtxChannel.serialPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isInputShutdown() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.channel.rxtx.RxtxChannel.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.ChannelFuture shutdownInput() {
        // Байткод инструкций: 7
        // Строковые константы: "shutdownInput"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, io.netty.channel.rxtx.RxtxChannel.newFailedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.remoteAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.localAddress0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.rxtx.RxtxChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
