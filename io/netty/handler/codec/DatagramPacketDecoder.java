package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DatagramPacketDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DatagramPacketDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.MessageToMessageDecoder decoder;

    // ========== МЕТОДЫ ==========

    public DatagramPacketDecoder(io.netty.handler.codec.MessageToMessageDecoder arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "decoder"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.handler.codec.MessageToMessageDecoder.acceptInboundMessage
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.socket.DatagramPacket arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.socket.DatagramPacket.content, io.netty.handler.codec.MessageToMessageDecoder.decode
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRegistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelRegistered
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelUnregistered(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelUnregistered
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelActive
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelInactive
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelReadComplete
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.userEventTriggered
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.channelWritabilityChanged
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.exceptionCaught
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.handlerAdded
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.handlerRemoved
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSharable() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.isSharable
        // Доступ к полям: io.netty.handler.codec.DatagramPacketDecoder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.DatagramPacketDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
