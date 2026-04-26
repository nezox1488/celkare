package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ImmutableAsList.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ImmutableAsList extends com.google.common.collect.ImmutableList {

    // ========== МЕТОДЫ ==========

    ImmutableAsList() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ImmutableList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.collect.ImmutableCollection delegateCollection();

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableAsList.delegateCollection, com.google.common.collect.ImmutableCollection.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableAsList.delegateCollection, com.google.common.collect.ImmutableCollection.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableAsList.delegateCollection, com.google.common.collect.ImmutableCollection.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isPartialView() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ImmutableAsList.delegateCollection, com.google.common.collect.ImmutableCollection.isPartialView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.InvalidObjectException {
        // Байткод инструкций: 5
        // Строковые константы: "Use SerializedForm"
        // Вызовы методов: java.io.InvalidObjectException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object writeReplace() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableAsList.delegateCollection, com.google.common.collect.ImmutableAsList$SerializedForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
