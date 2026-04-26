package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/StringType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StringType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private static final int maxJavaCharUtf8Length;
    private final int maxLength;

    // ========== МЕТОДЫ ==========

    public StringType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.StringType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringType(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.StringType.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 66
        // Строковые константы: "Cannot receive string longer t...", " bytes (got %s bytes)", "Cannot receive string longer t..."
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.StringType.maxLength, com.viaversion.viaversion.api.type.types.StringType.maxJavaCharUtf8Length, java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.String arg1) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Строковые константы: "Cannot send string longer than..."
        // Вызовы методов: java.lang.String.length, java.lang.Integer.valueOf, com.google.common.base.Preconditions.checkArgument, java.lang.String.getBytes, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive
        // Доступ к полям: com.viaversion.viaversion.api.type.types.StringType.maxLength, java.nio.charset.StandardCharsets.UTF_8, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.StringType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.StringType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
