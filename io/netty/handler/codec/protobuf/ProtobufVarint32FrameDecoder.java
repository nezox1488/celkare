package io.netty.handler.codec.protobuf;

// Декомпилировано с демаппингом из: io/netty/handler/codec/protobuf/ProtobufVarint32FrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ProtobufVarint32FrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== МЕТОДЫ ==========

    public ProtobufVarint32FrameDecoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 47
        // Строковые константы: "negative length: "
        // Вызовы методов: io.netty.buffer.ByteBuf.markReaderIndex, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.protobuf.ProtobufVarint32FrameDecoder.readRawVarint32, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int readRawVarint32(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 139
        // Строковые константы: "malformed varint."
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.markReaderIndex, io.netty.buffer.ByteBuf.readByte, io.netty.buffer.ByteBuf.resetReaderIndex, io.netty.handler.codec.CorruptedFrameException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
