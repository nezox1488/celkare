package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableBiMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class RegularImmutableBiMap extends com.google.common.collect.ImmutableBiMap {

    // ========== ПОЛЯ ==========
    static final com.google.common.collect.RegularImmutableBiMap EMPTY;
    static final double MAX_LOAD_FACTOR = 1.2;
    private final transient com.google.common.collect.ImmutableMapEntry[] keyTable;
    private final transient com.google.common.collect.ImmutableMapEntry[] valueTable;
    private final transient java.util.Map$Entry[] entries;
    private final transient int mask;
    private final transient int hashCode;
    private transient com.google.common.collect.ImmutableBiMap inverse;

    // ========== МЕТОДЫ ==========

    static com.google.common.collect.RegularImmutableBiMap fromEntries(java.util.Map$Entry[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableBiMap.fromEntryArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableBiMap fromEntryArray(int arg0, java.util.Map$Entry[] arg1) {
        // Байткод инструкций: 155
        // Числовые константы: 1.2
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndex, com.google.common.collect.Hashing.closedTableSize, com.google.common.collect.ImmutableMapEntry.createEntryArray, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RegularImmutableBiMap(com.google.common.collect.ImmutableMapEntry[] arg0, com.google.common.collect.ImmutableMapEntry[] arg1, java.util.Map$Entry[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.collect.ImmutableBiMap.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.keyTable, com.google.common.collect.RegularImmutableBiMap.valueTable, com.google.common.collect.RegularImmutableBiMap.entries, com.google.common.collect.RegularImmutableBiMap.mask, com.google.common.collect.RegularImmutableBiMap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkNoConflictInValueBucket(java.lang.Object arg0, java.util.Map$Entry arg1, com.google.common.collect.ImmutableMapEntry arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "value"
        // Вызовы методов: com.google.common.collect.ImmutableMapEntry.getValue, java.lang.Object.equals, com.google.common.collect.RegularImmutableBiMap.checkNoConflict, com.google.common.collect.ImmutableMapEntry.getNextInValueBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.RegularImmutableMap.get
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.keyTable, com.google.common.collect.RegularImmutableBiMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSet createEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.RegularImmutableBiMap.isEmpty, com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableMapEntrySet$RegularEntrySet.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isHashCodeFast() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean isPartialView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.collect.ImmutableBiMap inverse() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.RegularImmutableBiMap.isEmpty, com.google.common.collect.ImmutableBiMap.of, com.google.common.collect.RegularImmutableBiMap$Inverse.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.BiMap inverse() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.RegularImmutableBiMap.inverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMapEntry[] access$100(com.google.common.collect.RegularImmutableBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.valueTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(com.google.common.collect.RegularImmutableBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.google.common.collect.RegularImmutableBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Map$Entry[] access$400(com.google.common.collect.RegularImmutableBiMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableBiMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
