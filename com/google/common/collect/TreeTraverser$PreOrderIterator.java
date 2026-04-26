package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/TreeTraverser$PreOrderIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TreeTraverser$PreOrderIterator extends com.google.common.collect.UnmodifiableIterator {

    // ========== ПОЛЯ ==========
    private final java.util.Deque stack;
    final com.google.common.collect.TreeTraverser this$0;

    // ========== МЕТОДЫ ==========

    TreeTraverser$PreOrderIterator(com.google.common.collect.TreeTraverser arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>, java.util.ArrayDeque.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.Iterators.singletonIterator, java.util.Deque.addLast
        // Доступ к полям: com.google.common.collect.TreeTraverser$PreOrderIterator.this$0, com.google.common.collect.TreeTraverser$PreOrderIterator.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Deque.isEmpty
        // Доступ к полям: com.google.common.collect.TreeTraverser$PreOrderIterator.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.Deque.getLast, java.util.Iterator.next, com.google.common.base.Preconditions.checkNotNull, java.util.Iterator.hasNext, java.util.Deque.removeLast
        // Доступ к полям: com.google.common.collect.TreeTraverser$PreOrderIterator.stack, com.google.common.collect.TreeTraverser$PreOrderIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
