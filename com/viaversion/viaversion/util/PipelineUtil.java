package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/PipelineUtil.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PipelineUtil {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method DECODE_METHOD;
    private static final java.lang.reflect.Method ENCODE_METHOD;
    private static final java.lang.reflect.Method MTM_DECODE;

    // ========== МЕТОДЫ ==========

    public PipelineUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List callDecode(io.netty.handler.codec.ByteToMessageDecoder arg0, io.netty.channel.ChannelHandlerContext arg1, java.lang.Object arg2) throws java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.reflect.Method.invoke, java.lang.IllegalAccessException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.util.PipelineUtil.DECODE_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void callEncode(io.netty.handler.codec.MessageToByteEncoder arg0, io.netty.channel.ChannelHandlerContext arg1, java.lang.Object arg2, io.netty.buffer.ByteBuf arg3) throws java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.IllegalAccessException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.util.PipelineUtil.ENCODE_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List callDecode(io.netty.handler.codec.MessageToMessageDecoder arg0, io.netty.channel.ChannelHandlerContext arg1, java.lang.Object arg2) throws java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.reflect.Method.invoke, java.lang.IllegalAccessException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.util.PipelineUtil.MTM_DECODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean containsCause(java.lang.Throwable arg0, java.lang.Class arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAssignableFrom, java.lang.Throwable.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static io.netty.channel.ChannelHandlerContext getContextBefore(java.lang.String arg0, io.netty.channel.ChannelPipeline arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.channel.ChannelPipeline.names, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.ChannelPipeline.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.ChannelHandlerContext getPreviousContext(java.lang.String arg0, io.netty.channel.ChannelPipeline arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.channel.ChannelPipeline.toMap, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
