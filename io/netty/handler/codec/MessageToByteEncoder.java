package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/MessageToByteEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class MessageToByteEncoder extends io.netty.channel.ChannelOutboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.util.internal.TypeParameterMatcher matcher;
    private final boolean preferDirect;

    // ========== МЕТОДЫ ==========

    protected MessageToByteEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageToByteEncoder(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageToByteEncoder(boolean arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "I"
        // Вызовы методов: io.netty.channel.ChannelOutboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.find
        // Доступ к полям: io.netty.handler.codec.MessageToByteEncoder.matcher, io.netty.handler.codec.MessageToByteEncoder.preferDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MessageToByteEncoder(java.lang.Class arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.ChannelOutboundHandlerAdapter.<init>, io.netty.util.internal.TypeParameterMatcher.get
        // Доступ к полям: io.netty.handler.codec.MessageToByteEncoder.matcher, io.netty.handler.codec.MessageToByteEncoder.preferDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.internal.TypeParameterMatcher.match
        // Доступ к полям: io.netty.handler.codec.MessageToByteEncoder.matcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 95
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.acceptOutboundMessage, io.netty.handler.codec.MessageToByteEncoder.allocateBuffer, io.netty.handler.codec.MessageToByteEncoder.encode, io.netty.util.ReferenceCountUtil.release, io.netty.buffer.ByteBuf.isReadable и другие...
        // Доступ к полям: io.netty.handler.codec.MessageToByteEncoder.preferDirect, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf allocateBuffer(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.ioBuffer, io.netty.buffer.ByteBufAllocator.heapBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception;

    protected boolean isPreferDirect() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.MessageToByteEncoder.preferDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
