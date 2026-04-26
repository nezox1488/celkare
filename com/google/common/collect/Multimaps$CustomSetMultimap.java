package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Multimaps$CustomSetMultimap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Multimaps$CustomSetMultimap extends com.google.common.collect.AbstractSetMultimap {

    // ========== ПОЛЯ ==========
    transient com.google.common.base.Supplier factory;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Multimaps$CustomSetMultimap(java.util.Map arg0, com.google.common.base.Supplier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.AbstractSetMultimap.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSetMultimap.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Set createCollection() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Supplier.get
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSetMultimap.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject, com.google.common.collect.Multimaps$CustomSetMultimap.backingMap
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSetMultimap.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, com.google.common.collect.Multimaps$CustomSetMultimap.setMap
        // Доступ к полям: com.google.common.collect.Multimaps$CustomSetMultimap.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Collection createCollection() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Multimaps$CustomSetMultimap.createCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
