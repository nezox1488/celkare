package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/ReplayingDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ReplayingDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    static final io.netty.util.Signal REPLAY;
    private final io.netty.handler.codec.ReplayingDecoderByteBuf replayable;
    private java.lang.Object state;
    private int checkpoint;

    // ========== МЕТОДЫ ==========

    protected ReplayingDecoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ReplayingDecoder(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.codec.ReplayingDecoderByteBuf.<init>
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoder.replayable, io.netty.handler.codec.ReplayingDecoder.checkpoint, io.netty.handler.codec.ReplayingDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void checkpoint() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.internalBuffer, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoder.checkpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void checkpoint(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.checkpoint, io.netty.handler.codec.ReplayingDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object state() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object state(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void channelInputClosed(io.netty.channel.ChannelHandlerContext arg0, java.util.List arg1) throws java.lang.Exception {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.terminate, io.netty.handler.codec.ReplayingDecoder.internalBuffer, io.netty.handler.codec.ReplayingDecoder.callDecode, io.netty.handler.codec.ReplayingDecoderByteBuf.setCumulation, io.netty.handler.codec.ReplayingDecoder.decodeLast
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoder.replayable, io.netty.handler.codec.ReplayingDecoder.cumulation, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.ReplayingDecoder.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void callDecode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) {
        // Байткод инструкций: 148
        // Строковые константы: ".decode() must consume the inb...", ".decode() method must consume ..."
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoderByteBuf.setCumulation, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readerIndex, java.util.List.size, io.netty.handler.codec.ReplayingDecoder.fireChannelRead и другие...
        // Доступ к полям: io.netty.handler.codec.ReplayingDecoder.replayable, io.netty.handler.codec.ReplayingDecoder.checkpoint, io.netty.handler.codec.ReplayingDecoder.state, io.netty.handler.codec.ReplayingDecoder.REPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
