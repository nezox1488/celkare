package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Serialization.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Serialization {

    // ========== МЕТОДЫ ==========

    private Serialization() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int readCount(java.io.ObjectInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.ObjectInputStream.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void writeMap(java.util.Map arg0, java.io.ObjectOutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Map.size, java.io.ObjectOutputStream.writeInt, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMap(java.util.Map arg0, java.io.ObjectInputStream arg1) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.ObjectInputStream.readInt, com.google.common.collect.Serialization.populateMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMap(java.util.Map arg0, java.io.ObjectInputStream arg1, int arg2) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void writeMultiset(com.google.common.collect.Multiset arg0, java.io.ObjectOutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.Multiset.entrySet, java.util.Set.size, java.io.ObjectOutputStream.writeInt, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMultiset(com.google.common.collect.Multiset arg0, java.io.ObjectInputStream arg1) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.ObjectInputStream.readInt, com.google.common.collect.Serialization.populateMultiset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMultiset(com.google.common.collect.Multiset arg0, java.io.ObjectInputStream arg1, int arg2) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt, com.google.common.collect.Multiset.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void writeMultimap(com.google.common.collect.Multimap arg0, java.io.ObjectOutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: com.google.common.collect.Multimap.asMap, java.util.Map.size, java.io.ObjectOutputStream.writeInt, java.util.Map.entrySet, java.util.Set.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMultimap(com.google.common.collect.Multimap arg0, java.io.ObjectInputStream arg1) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.ObjectInputStream.readInt, com.google.common.collect.Serialization.populateMultimap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void populateMultimap(com.google.common.collect.Multimap arg0, java.io.ObjectInputStream arg1, int arg2) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 36
        // Вызовы методов: java.io.ObjectInputStream.readObject, com.google.common.collect.Multimap.get, java.io.ObjectInputStream.readInt, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.Serialization$FieldSetter getFieldSetter(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Class.getDeclaredField, com.google.common.collect.Serialization$FieldSetter.<init>, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
