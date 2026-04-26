package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/VarLongType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VarLongType extends com.viaversion.viaversion.api.type.Type implements com.viaversion.viaversion.api.type.TypeConverter {

    // ========== МЕТОДЫ ==========

    public VarLongType() {
        // Байткод инструкций: 5
        // Строковые константы: "VarLong"
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long readPrimitive(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "VarLong too big"
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void writePrimitive(io.netty.buffer.ByteBuf arg0, long arg1) {
        // Байткод инструкций: 28
        // Числовые константы: 127
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Long read(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarLongType.readPrimitive, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Long.longValue, com.viaversion.viaversion.api.type.types.VarLongType.writePrimitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Long from(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Number.longValue, java.lang.Long.valueOf, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarLongType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarLongType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object from(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarLongType.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
