package com.viaversion.viaversion.api.type.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/UUIDIntArrayType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class UUIDIntArrayType extends com.viaversion.viaversion.api.type.Type {

    // ========== МЕТОДЫ ==========

    public UUIDIntArrayType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID read(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, com.viaversion.viaversion.api.type.types.UUIDIntArrayType.uuidFromIntArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.util.UUID arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.api.type.types.UUIDIntArrayType.uuidToIntArray, io.netty.buffer.ByteBuf.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.UUID uuidFromIntArray(int[] arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: java.util.UUID.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] uuidToIntArray(java.util.UUID arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.UUID.getMostSignificantBits, java.util.UUID.getLeastSignificantBits, com.viaversion.viaversion.api.type.types.UUIDIntArrayType.bitsToIntArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] bitsToIntArray(long arg0, long arg1) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.UUIDIntArrayType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.UUIDIntArrayType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
