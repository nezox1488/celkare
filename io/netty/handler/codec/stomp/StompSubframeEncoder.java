package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompSubframeEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StompSubframeEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== МЕТОДЫ ==========

    public StompSubframeEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.stomp.StompSubframe arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeEncoder.encodeFrame, java.util.List.add, io.netty.handler.codec.stomp.StompSubframeEncoder.encodeContent и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.ByteBuf encodeContent(io.netty.handler.codec.stomp.StompContentSubframe arg0, io.netty.channel.ChannelHandlerContext arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.stomp.StompContentSubframe.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.writeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.ByteBuf encodeFrame(io.netty.handler.codec.stomp.StompHeadersSubframe arg0, io.netty.channel.ChannelHandlerContext arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.stomp.StompHeadersSubframe.command, io.netty.handler.codec.stomp.StompCommand.toString, io.netty.buffer.ByteBuf.writeCharSequence
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.AsciiHeadersEncoder$SeparatorType.COLON, io.netty.handler.codec.AsciiHeadersEncoder$NewlineType.LF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
