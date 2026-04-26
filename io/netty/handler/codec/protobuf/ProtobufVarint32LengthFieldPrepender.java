package io.netty.handler.codec.protobuf;

// Декомпилировано с демаппингом из: io/netty/handler/codec/protobuf/ProtobufVarint32LengthFieldPrepender.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ProtobufVarint32LengthFieldPrepender extends io.netty.handler.codec.MessageToByteEncoder {

    // ========== МЕТОДЫ ==========

    public ProtobufVarint32LengthFieldPrepender() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToByteEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.protobuf.ProtobufVarint32LengthFieldPrepender.computeRawVarint32Size, io.netty.buffer.ByteBuf.ensureWritable, io.netty.handler.codec.protobuf.ProtobufVarint32LengthFieldPrepender.writeRawVarint32, io.netty.buffer.ByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void writeRawVarint32(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int computeRawVarint32Size(int arg0) {
        // Байткод инструкций: 30
        // Числовые константы: -2097152, -268435456
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.protobuf.ProtobufVarint32LengthFieldPrepender.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
