package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Collections2$TransformedCollection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Collections2$TransformedCollection extends java.util.AbstractCollection {

    // ========== ПОЛЯ ==========
    final java.util.Collection fromCollection;
    final com.google.common.base.Function function;

    // ========== МЕТОДЫ ==========

    Collections2$TransformedCollection(java.util.Collection arg0, com.google.common.base.Function arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.AbstractCollection.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection, com.google.common.collect.Collections2$TransformedCollection.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collection.clear
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collection.isEmpty
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collection.iterator, com.google.common.collect.Iterators.transform
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection, com.google.common.collect.Collections2$TransformedCollection.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Spliterator spliterator() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collection.spliterator, com.google.common.collect.CollectSpliterators.map
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection, com.google.common.collect.Collections2$TransformedCollection.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEach(java.util.function.Consumer arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.forEach
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean removeIf(java.util.function.Predicate arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Collection.removeIf
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collection.size
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.fromCollection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean lambda$removeIf$1(java.util.function.Predicate arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Function.apply, java.util.function.Predicate.test
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$forEach$0(java.util.function.Consumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Function.apply, java.util.function.Consumer.accept
        // Доступ к полям: com.google.common.collect.Collections2$TransformedCollection.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
