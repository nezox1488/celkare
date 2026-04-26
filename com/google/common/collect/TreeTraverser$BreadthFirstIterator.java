package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeTraverser$BreadthFirstIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeTraverser$BreadthFirstIterator extends com.google.common.collect.UnmodifiableIterator implements com.google.common.collect.PeekingIterator {

    // ========== ПОЛЯ ==========
    private final java.util.Queue queue;
    final com.google.common.collect.TreeTraverser this$0;

    // ========== МЕТОДЫ ==========

    TreeTraverser$BreadthFirstIterator(com.google.common.collect.TreeTraverser arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>, java.util.ArrayDeque.<init>, java.util.Queue.add
        // Доступ к полям: com.google.common.collect.TreeTraverser$BreadthFirstIterator.this$0, com.google.common.collect.TreeTraverser$BreadthFirstIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Queue.isEmpty
        // Доступ к полям: com.google.common.collect.TreeTraverser$BreadthFirstIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Queue.element
        // Доступ к полям: com.google.common.collect.TreeTraverser$BreadthFirstIterator.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Queue.remove, com.google.common.collect.TreeTraverser.children, com.google.common.collect.Iterables.addAll
        // Доступ к полям: com.google.common.collect.TreeTraverser$BreadthFirstIterator.queue, com.google.common.collect.TreeTraverser$BreadthFirstIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
