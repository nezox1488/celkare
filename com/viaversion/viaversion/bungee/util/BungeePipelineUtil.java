package com.viaversion.viaversion.bungee.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/util/BungeePipelineUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeePipelineUtil {

    // ========== ПОЛЯ ==========
    private static java.lang.reflect.Method DECODE_METHOD;
    private static java.lang.reflect.Method ENCODE_METHOD;

    // ========== МЕТОДЫ ==========

    public BungeePipelineUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List callDecode(io.netty.handler.codec.MessageToMessageDecoder arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.reflect.Method.invoke, java.lang.IllegalAccessException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.bungee.util.BungeePipelineUtil.DECODE_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf callEncode(io.netty.handler.codec.MessageToByteEncoder arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.buffer.ByteBuf arg2) throws java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer, java.lang.reflect.Method.invoke, java.lang.IllegalAccessException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.bungee.util.BungeePipelineUtil.ENCODE_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf decompress(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "decompress", "decompress"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.get, io.netty.channel.ChannelPipeline.context, com.viaversion.viaversion.bungee.util.BungeePipelineUtil.callDecode, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.buffer.ByteBuf compress(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "compress", "compress"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.get, io.netty.channel.ChannelPipeline.context, com.viaversion.viaversion.bungee.util.BungeePipelineUtil.callEncode, java.lang.reflect.InvocationTargetException.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
