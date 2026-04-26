package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/ListBinaryTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ListBinaryTag implements com.viaversion.viaversion.libs.kyori.adventure.nbt.ListTagSetter, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag, java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag empty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTagImpl.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag from(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.builder, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag$Builder.add, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListTagBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag$Builder builder(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Cannot create a list of "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListTagBuilder.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.END
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag method7(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0, java.util.List arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "Cannot create a list of "
        // Вызовы методов: java.util.List.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.empty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.END
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType type() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType listType() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.elementType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType elementType();

    public abstract int size();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag get(int arg0);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag set(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1, java.util.function.Consumer arg2);

    public abstract com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag remove(int arg0, java.util.function.Consumer arg1);

    public byte getByte(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getByte(int arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(int arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getLong(int arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float getFloat(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFloat(int arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.floatValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDouble(int arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.numeric, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public byte[] getByteArray(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getByteArray(int arg0, byte[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.StringBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.empty, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.empty, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.elementType
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag getCompound(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.empty, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.getCompound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag getCompound(int arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getIntArray(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.IntArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getIntArray(int arg0, int[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.IntArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long[] getLongArray(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.LongArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long[] getLongArray(int arg0, long[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.LongArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.stream.Stream stream();

}
