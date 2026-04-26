package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/LengthFieldPrepender.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LengthFieldPrepender extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private final java.nio.ByteOrder byteOrder;
    private final int lengthFieldLength;
    private final boolean lengthIncludesLengthFieldLength;
    private final int lengthAdjustment;

    // ========== МЕТОДЫ ==========

    public LengthFieldPrepender(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.LengthFieldPrepender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldPrepender(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.LengthFieldPrepender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldPrepender(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.LengthFieldPrepender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldPrepender(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.LengthFieldPrepender.<init>
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldPrepender(java.nio.ByteOrder arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 47
        // Строковые константы: "lengthFieldLength must be eith...", "byteOrder"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.LengthFieldPrepender.byteOrder, io.netty.handler.codec.LengthFieldPrepender.lengthFieldLength, io.netty.handler.codec.LengthFieldPrepender.lengthIncludesLengthFieldLength, io.netty.handler.codec.LengthFieldPrepender.lengthAdjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 169
        // Строковые константы: "Adjusted frame length (", ") is less than zero", "length does not fit into a byt..." и еще 3
        // Числовые константы: 65536, 16777216
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.LengthFieldPrepender.lengthAdjustment, io.netty.handler.codec.LengthFieldPrepender.lengthIncludesLengthFieldLength, io.netty.handler.codec.LengthFieldPrepender.lengthFieldLength, io.netty.handler.codec.LengthFieldPrepender.byteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.LengthFieldPrepender.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
