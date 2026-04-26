package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/BinaryTreeTraverser.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class BinaryTreeTraverser extends com.google.common.collect.TreeTraverser {

    // ========== МЕТОДЫ ==========

    public BinaryTreeTraverser() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.TreeTraverser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.google.common.base.Optional leftChild(java.lang.Object arg0);

    public abstract com.google.common.base.Optional rightChild(java.lang.Object arg0);

    public final java.lang.Iterable children(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.BinaryTreeTraverser$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.UnmodifiableIterator preOrderIterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.BinaryTreeTraverser$PreOrderIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.common.collect.UnmodifiableIterator postOrderIterator(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.BinaryTreeTraverser$PostOrderIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.collect.FluentIterable inOrderTraversal(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.BinaryTreeTraverser$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void pushIfPresent(java.util.Deque arg0, com.google.common.base.Optional arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.util.Deque.addLast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void acceptIfPresent(java.util.function.Consumer arg0, com.google.common.base.Optional arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.util.function.Consumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$000(java.util.function.Consumer arg0, com.google.common.base.Optional arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.BinaryTreeTraverser.acceptIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(java.util.Deque arg0, com.google.common.base.Optional arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.BinaryTreeTraverser.pushIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
