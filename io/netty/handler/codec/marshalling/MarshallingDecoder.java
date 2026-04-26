package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/MarshallingDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MarshallingDecoder extends io.netty.handler.codec.LengthFieldBasedFrameDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.marshalling.UnmarshallerProvider provider;

    // ========== МЕТОДЫ ==========

    public MarshallingDecoder(io.netty.handler.codec.marshalling.UnmarshallerProvider arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 1048576
        // Вызовы методов: io.netty.handler.codec.marshalling.MarshallingDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MarshallingDecoder(io.netty.handler.codec.marshalling.UnmarshallerProvider arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.MarshallingDecoder.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.decode, io.netty.handler.codec.marshalling.UnmarshallerProvider.getUnmarshaller, io.netty.handler.codec.marshalling.ChannelBufferByteInput.<init>, org.jboss.marshalling.Unmarshaller.start, org.jboss.marshalling.Unmarshaller.readObject
        // Доступ к полям: io.netty.handler.codec.marshalling.MarshallingDecoder.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.buffer.ByteBuf extractFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.slice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
