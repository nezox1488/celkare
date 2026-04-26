package io.netty.handler.codec.protobuf;

// Декомпилировано с демаппингом из: io/netty/handler/codec/protobuf/ProtobufDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ProtobufDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final boolean HAS_PARSER;
    private final com.google.protobuf.MessageLite prototype;
    private final com.google.protobuf.ExtensionRegistryLite extensionRegistry;

    // ========== МЕТОДЫ ==========

    public ProtobufDecoder(com.google.protobuf.MessageLite arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.protobuf.ProtobufDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ProtobufDecoder(com.google.protobuf.MessageLite arg0, com.google.protobuf.ExtensionRegistry arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.protobuf.ProtobufDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ProtobufDecoder(com.google.protobuf.MessageLite arg0, com.google.protobuf.ExtensionRegistryLite arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "prototype"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.lang.NullPointerException.<init>, com.google.protobuf.MessageLite.getDefaultInstanceForType
        // Доступ к полям: io.netty.handler.codec.protobuf.ProtobufDecoder.prototype, io.netty.handler.codec.protobuf.ProtobufDecoder.extensionRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 92
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.hasArray, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.arrayOffset, io.netty.buffer.ByteBuf.readerIndex и другие...
        // Доступ к полям: io.netty.handler.codec.protobuf.ProtobufDecoder.extensionRegistry, io.netty.handler.codec.protobuf.ProtobufDecoder.HAS_PARSER, io.netty.handler.codec.protobuf.ProtobufDecoder.prototype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.protobuf.ProtobufDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
