package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/TopMostTraversalEngine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class TopMostTraversalEngine extends com.sun.javafx.scene.traversal.TraversalEngine {

    // ========== МЕТОДЫ ==========

    protected TopMostTraversalEngine() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.TopMostTraversalEngine.DEFAULT_ALGORITHM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TopMostTraversalEngine(com.sun.javafx.scene.traversal.Algorithm arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node trav(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: javafx.scene.Node.getParent, com.sun.javafx.scene.ParentHelper.getTraversalEngine, com.sun.javafx.scene.traversal.ParentTraversalEngine.canTraverse, com.sun.javafx.scene.traversal.ParentTraversalEngine.select, javafx.scene.Parent.getParent и другие...
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.NEXT, com.sun.javafx.scene.traversal.Direction.NEXT_IN_LINE, com.sun.javafx.scene.traversal.Direction.PREVIOUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void focusAndNotify(javafx.scene.Node arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Node.requestFocus, com.sun.javafx.scene.traversal.TopMostTraversalEngine.notifyTreeTraversedTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyTreeTraversedTo(javafx.scene.Node arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.Node.getParent, com.sun.javafx.scene.ParentHelper.getTraversalEngine, com.sun.javafx.scene.traversal.ParentTraversalEngine.notifyTraversedTo, javafx.scene.Parent.getParent, com.sun.javafx.scene.traversal.TopMostTraversalEngine.notifyTraversedTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node traverseToFirst() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.traversal.TopMostTraversalEngine.selectFirst, com.sun.javafx.scene.traversal.TopMostTraversalEngine.focusAndNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.Node traverseToLast() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.traversal.TopMostTraversalEngine.selectLast, com.sun.javafx.scene.traversal.TopMostTraversalEngine.focusAndNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
