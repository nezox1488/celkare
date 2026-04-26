package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/IntType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntType extends com.viaversion.viaversion.api.type.Type implements com.viaversion.viaversion.api.type.TypeConverter {

    // ========== МЕТОДЫ ==========

    public IntType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Integer read(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.intValue, io.netty.buffer.ByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Integer from(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Number.intValue, java.lang.Integer.valueOf, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.IntType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.IntType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object from(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.IntType.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
