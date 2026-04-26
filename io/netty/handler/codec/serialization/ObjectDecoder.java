package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/ObjectDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ObjectDecoder extends io.netty.handler.codec.LengthFieldBasedFrameDecoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.serialization.ClassResolver classResolver;

    // ========== МЕТОДЫ ==========

    public ObjectDecoder(io.netty.handler.codec.serialization.ClassResolver arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 1048576
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectDecoder(int arg0, io.netty.handler.codec.serialization.ClassResolver arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoder.classResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.decode, io.netty.buffer.ByteBufInputStream.<init>, io.netty.handler.codec.serialization.CompactObjectInputStream.<init>, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.close
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoder.classResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
