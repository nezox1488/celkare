package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/BinaryTreeTraverser$PreOrderIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinaryTreeTraverser$PreOrderIterator extends com.google.common.collect.UnmodifiableIterator implements com.google.common.collect.PeekingIterator {

    // ========== ПОЛЯ ==========
    private final java.util.Deque stack;
    final com.google.common.collect.BinaryTreeTraverser this$0;

    // ========== МЕТОДЫ ==========

    BinaryTreeTraverser$PreOrderIterator(com.google.common.collect.BinaryTreeTraverser arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>, java.util.ArrayDeque.<init>, java.util.Deque.addLast
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.this$0, com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Deque.isEmpty
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Deque.removeLast, com.google.common.collect.BinaryTreeTraverser.rightChild, com.google.common.collect.BinaryTreeTraverser.access$100, com.google.common.collect.BinaryTreeTraverser.leftChild
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.stack, com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peek() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Deque.getLast
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
