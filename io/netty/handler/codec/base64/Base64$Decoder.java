package io.netty.handler.codec.base64;

// Декомпилировано с демаппингом из: io/netty/handler/codec/base64/Base64$Decoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Base64$Decoder implements io.netty.util.ByteProcessor {

    // ========== ПОЛЯ ==========
    private final byte[] field197;
    private int b4Posn;
    private byte sbiCrop;
    private byte sbiDecode;
    private byte[] decodabet;
    private int outBuffPosn;
    private io.netty.buffer.ByteBuf dest;

    // ========== МЕТОДЫ ==========

    private Base64$Decoder() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.base64.Base64$Decoder.b4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.buffer.ByteBuf decode(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, io.netty.buffer.ByteBufAllocator arg3, io.netty.handler.codec.base64.Base64Dialect arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.handler.codec.base64.Base64.decodedBufferSize, io.netty.buffer.ByteBufAllocator.buffer, io.netty.buffer.ByteBuf.order, io.netty.handler.codec.base64.Base64.access$100, io.netty.buffer.ByteBuf.forEachByte
        // Доступ к полям: io.netty.handler.codec.base64.Base64$Decoder.dest, io.netty.handler.codec.base64.Base64$Decoder.decodabet, io.netty.handler.codec.base64.Base64$Decoder.outBuffPosn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean process(byte arg0) throws java.lang.Exception {
        // Байткод инструкций: 81
        // Строковые константы: "invalid bad Base64 input chara...", " (decimal)"
        // Вызовы методов: io.netty.handler.codec.base64.Base64$Decoder.decode4to3, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.base64.Base64$Decoder.sbiCrop, io.netty.handler.codec.base64.Base64$Decoder.decodabet, io.netty.handler.codec.base64.Base64$Decoder.sbiDecode, io.netty.handler.codec.base64.Base64$Decoder.b4, io.netty.handler.codec.base64.Base64$Decoder.b4Posn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int decode4to3(byte[] arg0, io.netty.buffer.ByteBuf arg1, int arg2, byte[] arg3) {
        // Байткод инструкций: 247
        // Строковые константы: "not encoded in Base64", "not encoded in Base64", "not encoded in Base64"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.setByte, io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.setShort, io.netty.buffer.ByteBuf.setMedium и другие...
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Base64$Decoder(io.netty.handler.codec.base64.Base64$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.base64.Base64$Decoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
