package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/ByteArrayBinaryTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ByteArrayBinaryTag implements com.viaversion.viaversion.libs.kyori.adventure.nbt.ArrayBinaryTag, java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTag method7(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTagImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType type() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract byte[] value();

    public abstract int size();

    public abstract byte get(int arg0);

}
