package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/BinaryTagType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class BinaryTagType implements java.util.function.Predicate {

    // ========== ПОЛЯ ==========
    private static final java.util.List TYPES;

    // ========== МЕТОДЫ ==========

    public BinaryTagType() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract byte method10();

    abstract boolean numeric();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag read(java.io.DataInput arg0) throws java.io.IOException;

    public abstract void write(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0, java.io.DataOutput arg1) throws java.io.IOException;

    static void writeUntyped(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1, java.io.DataOutput arg2) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType method7(byte arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.List.size, java.util.List.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.id, java.lang.String.valueOf, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType register(java.lang.Class arg0, byte arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType$Reader arg2, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType$Writer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType$Impl.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType registerNumeric(java.lang.Class arg0, byte arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType$Reader arg2, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType$Writer arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType$Impl$Numeric.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType register(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean test(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean test(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.test
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
