package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/CompoundBinaryTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface CompoundBinaryTag implements com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundTagSetter, java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag from(java.util.Map arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.empty, java.util.HashMap.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundTagBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType type() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.Set keySet();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag get(java.lang.String arg0);

    public boolean getBoolean(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getBoolean(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getByte(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract byte getByte(java.lang.String arg0, byte arg1);

    public short getShort(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract short getShort(java.lang.String arg0, short arg1);

    public int getInt(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getInt(java.lang.String arg0, int arg1);

    public long getLong(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public abstract long getLong(java.lang.String arg0, long arg1);

    public float getFloat(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public abstract float getFloat(java.lang.String arg0, float arg1);

    public double getDouble(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract double getDouble(java.lang.String arg0, double arg1);

    public abstract byte[] getByteArray(java.lang.String arg0);

    public abstract byte[] getByteArray(java.lang.String arg0, byte[] arg1);

    public java.lang.String getString(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String getString(java.lang.String arg0, java.lang.String arg1);

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.empty, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg1);

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.empty, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg2);

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag getCompound(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.empty, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.getCompound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag getCompound(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg1);

    public abstract int[] getIntArray(java.lang.String arg0);

    public abstract int[] getIntArray(java.lang.String arg0, int[] arg1);

    public abstract long[] getLongArray(java.lang.String arg0);

    public abstract long[] getLongArray(java.lang.String arg0, long[] arg1);

}
