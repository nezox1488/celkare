package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/BinaryTreeTraverser$PostOrderIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinaryTreeTraverser$PostOrderIterator extends com.google.common.collect.UnmodifiableIterator {

    // ========== ПОЛЯ ==========
    private final java.util.Deque stack;
    private final java.util.BitSet hasExpanded;
    final com.google.common.collect.BinaryTreeTraverser this$0;

    // ========== МЕТОДЫ ==========

    BinaryTreeTraverser$PostOrderIterator(com.google.common.collect.BinaryTreeTraverser arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.collect.UnmodifiableIterator.<init>, java.util.ArrayDeque.<init>, java.util.Deque.addLast, java.util.BitSet.<init>
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.this$0, com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.stack, com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.hasExpanded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Deque.isEmpty
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object next() {
        // Байткод инструкций: 52
        // Вызовы методов: java.util.Deque.getLast, java.util.Deque.size, java.util.BitSet.get, java.util.Deque.removeLast, java.util.BitSet.clear и другие...
        // Доступ к полям: com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.stack, com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.hasExpanded, com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
