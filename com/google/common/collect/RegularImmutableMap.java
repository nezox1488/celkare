package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/RegularImmutableMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class RegularImmutableMap extends com.google.common.collect.ImmutableMap {

    // ========== ПОЛЯ ==========
    private final transient java.util.Map$Entry[] entries;
    private final transient com.google.common.collect.ImmutableMapEntry[] table;
    private final transient int mask;
    private static final double MAX_LOAD_FACTOR = 1.2;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    static com.google.common.collect.RegularImmutableMap fromEntries(java.util.Map$Entry[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableMap.fromEntryArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.RegularImmutableMap fromEntryArray(int arg0, java.util.Map$Entry[] arg1) {
        // Байткод инструкций: 117
        // Числовые константы: 1.2
        // Вызовы методов: com.google.common.base.Preconditions.checkPositionIndex, com.google.common.collect.ImmutableMapEntry.createEntryArray, com.google.common.collect.Hashing.closedTableSize, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RegularImmutableMap(java.util.Map$Entry[] arg0, com.google.common.collect.ImmutableMapEntry[] arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.collect.ImmutableMap.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableMap.entries, com.google.common.collect.RegularImmutableMap.table, com.google.common.collect.RegularImmutableMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void checkNoConflictInKeyBucket(java.lang.Object arg0, java.util.Map$Entry arg1, com.google.common.collect.ImmutableMapEntry arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "key"
        // Вызовы методов: com.google.common.collect.ImmutableMapEntry.getKey, java.lang.Object.equals, com.google.common.collect.RegularImmutableMap.checkNoConflict, com.google.common.collect.ImmutableMapEntry.getNextInKeyBucket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.RegularImmutableMap.get
        // Доступ к полям: com.google.common.collect.RegularImmutableMap.table, com.google.common.collect.RegularImmutableMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object get(java.lang.Object arg0, com.google.common.collect.ImmutableMapEntry[] arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.hashCode, com.google.common.collect.Hashing.smear, com.google.common.collect.ImmutableMapEntry.getKey, java.lang.Object.equals, com.google.common.collect.ImmutableMapEntry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.BiConsumer arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, java.util.function.BiConsumer.accept
        // Доступ к полям: com.google.common.collect.RegularImmutableMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.RegularImmutableMap.entries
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

    com.google.common.collect.ImmutableSet createEntrySet() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.ImmutableMapEntrySet$RegularEntrySet.<init>
        // Доступ к полям: com.google.common.collect.RegularImmutableMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableSet createKeySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableMap$KeySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.ImmutableCollection createValues() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.RegularImmutableMap$Values.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map$Entry[] access$000(com.google.common.collect.RegularImmutableMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.RegularImmutableMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
