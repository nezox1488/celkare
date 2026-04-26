package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/ArrayType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ArrayType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.type.Type elementType;

    // ========== МЕТОДЫ ==========

    public ArrayType(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 18
        // Строковые константы: " Array"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.api.type.Type.getTypeName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.api.type.Type.getOutputClass
        // Доступ к полям: com.viaversion.viaversion.api.type.types.ArrayType.elementType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Class getArrayClass(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.Array.newInstance, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.type.Type.getOutputClass, java.lang.reflect.Array.newInstance, com.viaversion.viaversion.api.type.Type.read
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.ArrayType.elementType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, com.viaversion.viaversion.api.type.Type.write
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.ArrayType.elementType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ArrayType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ArrayType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
