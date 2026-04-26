package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/HashBiMap$BiEntry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class HashBiMap$BiEntry extends com.google.common.collect.ImmutableEntry {

    // ========== ПОЛЯ ==========
    final int keyHash;
    final int valueHash;
    com.google.common.collect.HashBiMap$BiEntry nextInKToVBucket;
    com.google.common.collect.HashBiMap$BiEntry nextInVToKBucket;
    com.google.common.collect.HashBiMap$BiEntry nextInKeyInsertionOrder;
    com.google.common.collect.HashBiMap$BiEntry prevInKeyInsertionOrder;

    // ========== МЕТОДЫ ==========

    HashBiMap$BiEntry(java.lang.Object arg0, int arg1, java.lang.Object arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableEntry.<init>
        // Доступ к полям: com.google.common.collect.HashBiMap$BiEntry.keyHash, com.google.common.collect.HashBiMap$BiEntry.valueHash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
