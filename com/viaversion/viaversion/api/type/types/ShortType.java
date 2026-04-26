package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/ShortType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ShortType extends com.viaversion.viaversion.api.type.Type implements com.viaversion.viaversion.api.type.TypeConverter {

    // ========== МЕТОДЫ ==========

    public ShortType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short readPrimitive(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBuf.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void writePrimitive(io.netty.buffer.ByteBuf arg0, short arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Short read(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.readShort, java.lang.Short.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Short.shortValue, io.netty.buffer.ByteBuf.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Short from(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Number.shortValue, java.lang.Short.valueOf, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ShortType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ShortType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object from(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ShortType.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
