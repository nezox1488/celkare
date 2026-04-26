package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/ParentTraversalEngine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class ParentTraversalEngine extends com.sun.javafx.scene.traversal.TraversalEngine {

    // ========== ПОЛЯ ==========
    private final javafx.scene.Parent root;
    private java.lang.Boolean overridenTraversability;

    // ========== МЕТОДЫ ==========

    public ParentTraversalEngine(javafx.scene.Parent arg0, com.sun.javafx.scene.traversal.Algorithm arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.ParentTraversalEngine.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParentTraversalEngine(javafx.scene.Parent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.traversal.TraversalEngine.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.ParentTraversalEngine.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOverriddenFocusTraversability(java.lang.Boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.scene.traversal.ParentTraversalEngine.overridenTraversability
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.Parent getRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.traversal.ParentTraversalEngine.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isParentTraversable() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Parent.isFocusTraversable, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.javafx.scene.traversal.ParentTraversalEngine.overridenTraversability, com.sun.javafx.scene.traversal.ParentTraversalEngine.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
