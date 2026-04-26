package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/BitSetType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BitSetType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final int length;
    private final int bytesLength;

    // ========== МЕТОДЫ ==========

    public BitSetType(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>, java.lang.Math.floorDiv
        // Доступ к полям: com.viaversion.viaversion.api.type.types.BitSetType.length, com.viaversion.viaversion.api.type.types.BitSetType.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.BitSet read(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.readBytes, java.util.BitSet.valueOf
        // Доступ к полям: com.viaversion.viaversion.api.type.types.BitSetType.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.util.BitSet arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "BitSet of length ", " larger than max length "
        // Вызовы методов: java.util.BitSet.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.viaversion.viaversion.api.type.types.BitSetType.length, com.viaversion.viaversion.api.type.types.BitSetType.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.BitSetType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.BitSetType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
