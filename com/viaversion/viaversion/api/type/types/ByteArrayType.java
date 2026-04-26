package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/ByteArrayType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ByteArrayType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final int length;

    // ========== МЕТОДЫ ==========

    public ByteArrayType(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.ByteArrayType.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteArrayType() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.ByteArrayType.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.buffer.ByteBuf arg0, byte[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Строковые константы: "Length does not match expected..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: com.viaversion.viaversion.api.type.types.ByteArrayType.length, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Строковые константы: "Length is fewer than readable ..."
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, io.netty.buffer.ByteBuf.isReadable, com.google.common.base.Preconditions.checkArgument, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: com.viaversion.viaversion.api.type.types.ByteArrayType.length, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ByteArrayType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ByteArrayType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
