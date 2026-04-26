package io.netty.channel.oio;

// Декомпилировано с демаппингом из: io/netty/channel/oio/OioByteStreamChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class OioByteStreamChannel extends io.netty.channel.oio.AbstractOioByteChannel {

    // ========== ПОЛЯ ==========
    private static final java.io.InputStream CLOSED_IN;
    private static final java.io.OutputStream CLOSED_OUT;
    private java.io.InputStream field14;
    private java.io.OutputStream field15;
    private java.nio.channels.WritableByteChannel outChannel;

    // ========== МЕТОДЫ ==========

    protected OioByteStreamChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioByteChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void activate(java.io.InputStream arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "input was set already", "output was set already", "is" и еще 1
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.is, io.netty.channel.oio.OioByteStreamChannel.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActive() {
        // Байткод инструкций: 26
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.is, io.netty.channel.oio.OioByteStreamChannel.CLOSED_IN, io.netty.channel.oio.OioByteStreamChannel.os, io.netty.channel.oio.OioByteStreamChannel.CLOSED_OUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int available() {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.InputStream.available
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.oio.OioByteStreamChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle, io.netty.channel.oio.OioByteStreamChannel.available, io.netty.buffer.ByteBuf.maxWritableBytes, java.lang.Math.min
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doWriteBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.channels.NotYetConnectedException.<init>, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.os
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWriteFileRegion(io.netty.channel.FileRegion arg0) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Числовые константы: -1
        // Вызовы методов: java.nio.channels.NotYetConnectedException.<init>, java.nio.channels.Channels.newChannel, io.netty.channel.FileRegion.transferTo, io.netty.channel.oio.OioByteStreamChannel.checkEOF, io.netty.channel.FileRegion.count
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.os, io.netty.channel.oio.OioByteStreamChannel.outChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkEOF(io.netty.channel.FileRegion arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "Expected to be able to write ", " bytes, but only wrote "
        // Вызовы методов: io.netty.channel.FileRegion.transferred, io.netty.channel.FileRegion.count, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.InputStream.close, java.io.OutputStream.close
        // Доступ к полям: io.netty.channel.oio.OioByteStreamChannel.is, io.netty.channel.oio.OioByteStreamChannel.os, io.netty.channel.oio.OioByteStreamChannel.CLOSED_IN, io.netty.channel.oio.OioByteStreamChannel.CLOSED_OUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
