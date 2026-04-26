package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DatagramPacketEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DatagramPacketEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.MessageToMessageEncoder encoder;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public DatagramPacketEncoder(io.netty.handler.codec.MessageToMessageEncoder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "encoder"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.acceptOutboundMessage, io.netty.channel.AddressedEnvelope.content, io.netty.channel.AddressedEnvelope.sender, io.netty.channel.AddressedEnvelope.recipient
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.AddressedEnvelope arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 76
        // Строковые константы: " must produce only one message...", " must produce only ByteBuf."
        // Вызовы методов: java.util.List.isEmpty, java.lang.AssertionError.<init>, io.netty.channel.AddressedEnvelope.content, io.netty.handler.codec.MessageToMessageEncoder.encode, java.util.List.size и другие...
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.$assertionsDisabled, io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.bind
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.connect
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.disconnect
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.close
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.deregister
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.read
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.flush
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.handlerAdded
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.handlerRemoved
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.exceptionCaught
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSharable() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.isSharable
        // Доступ к полям: io.netty.handler.codec.DatagramPacketEncoder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.DatagramPacketEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
