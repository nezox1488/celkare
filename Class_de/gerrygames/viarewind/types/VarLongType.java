package de.gerrygames.viarewind.types;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/types/VarLongType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VarLongType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    public static final de.gerrygames.viarewind.types.VarLongType VAR_LONG;

    // ========== МЕТОДЫ ==========

    public VarLongType() {
        // Байткод инструкций: 5
        // Строковые константы: "VarLong"
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Long read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Строковые константы: "VarLong too big"
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, java.lang.RuntimeException.<init>, java.lang.Long.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Long arg1) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Числовые константы: -128, 127
        // Вызовы методов: java.lang.Long.longValue, io.netty.buffer.ByteBuf.writeByte, java.lang.Long.valueOf, java.lang.Long.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: de.gerrygames.viarewind.types.VarLongType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: de.gerrygames.viarewind.types.VarLongType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
