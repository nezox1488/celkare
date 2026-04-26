package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/CompoundBinaryTagImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CompoundBinaryTagImpl extends com.viaversion.viaversion.libs.kyori.adventure.nbt.AbstractBinaryTag implements com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag EMPTY;
    private final java.util.Map tags;
    private final int hashCode;

    // ========== МЕТОДЫ ==========

    CompoundBinaryTagImpl(java.util.Map arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.AbstractBinaryTag.<init>, java.util.Collections.unmodifiableMap, java.util.Map.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.test
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag get(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag put(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag put(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag put(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.edit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag remove(java.lang.String arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.containsKey, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.edit
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte getByte(java.lang.String arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.byteValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short getShort(java.lang.String arg0, short arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.shortValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.SHORT, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.intValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.longValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float getFloat(java.lang.String arg0, float arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.floatValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.FLOAT, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.NumberBinaryTag.doubleValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.DOUBLE, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public byte[] getByteArray(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getByteArray(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.StringBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.STRING, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag getList(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.elementType, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.test
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag getCompound(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getIntArray(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.IntArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getIntArray(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.IntArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long[] getLongArray(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.LongArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long[] getLongArray(java.lang.String arg0, long[] arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.contains, java.util.Map.get, com.viaversion.viaversion.libs.kyori.adventure.nbt.LongArrayBinaryTag.value
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag edit(java.util.function.Consumer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.HashMap.<init>, java.util.function.Consumer.accept, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 6
        // Строковые константы: "tags"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "action"
        // Вызовы методов: java.util.Map.entrySet, java.util.Objects.requireNonNull, java.util.Set.forEach
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.String arg0, java.util.function.Consumer arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTagImpl.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$remove$3(java.lang.String arg0, java.util.function.Consumer arg1, java.util.Map arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.remove, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$put$2(java.util.Map arg0, java.util.Map arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$put$1(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.util.Map arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$put$0(java.lang.String arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg1, java.util.Map arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
