package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/TabOrderHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class TabOrderHelper {

    // ========== МЕТОДЫ ==========

    TabOrderHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javafx.scene.Node findPreviousFocusableInList(java.util.List arg0, int arg1) {
        // Байткод инструкций: 82
        // Вызовы методов: java.util.List.get, com.sun.javafx.scene.traversal.TabOrderHelper.isDisabledOrInvisible, com.sun.javafx.scene.ParentHelper.getTraversalEngine, com.sun.javafx.scene.traversal.ParentTraversalEngine.canTraverse, com.sun.javafx.scene.traversal.ParentTraversalEngine.selectLast и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isDisabledOrInvisible(javafx.scene.Node arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node.isDisabled, com.sun.javafx.scene.NodeHelper.isTreeVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static javafx.scene.Node findPreviousFocusablePeer(javafx.scene.Node arg0, javafx.scene.Parent arg1) {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.javafx.scene.traversal.TabOrderHelper.findPeers, javafx.scene.Parent.getChildrenUnmodifiable, javafx.collections.ObservableList.size, com.sun.javafx.scene.traversal.TabOrderHelper.findPreviousFocusableInList, java.util.List.indexOf и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List findPeers(javafx.scene.Node arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Parent.getChildrenUnmodifiable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.Node findNextFocusableInList(java.util.List arg0, int arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: java.util.List.size, java.util.List.get, com.sun.javafx.scene.traversal.TabOrderHelper.isDisabledOrInvisible, com.sun.javafx.scene.ParentHelper.getTraversalEngine, com.sun.javafx.scene.traversal.ParentTraversalEngine.isParentTraversable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.Node findNextFocusablePeer(javafx.scene.Node arg0, javafx.scene.Parent arg1, boolean arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.scene.Parent.getChildrenUnmodifiable, com.sun.javafx.scene.traversal.TabOrderHelper.findNextFocusableInList, com.sun.javafx.scene.traversal.TabOrderHelper.findPeers, java.util.List.indexOf, javafx.scene.Node.getParent и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.Node getFirstTargetNode(javafx.scene.Parent arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: com.sun.javafx.scene.traversal.TabOrderHelper.isDisabledOrInvisible, com.sun.javafx.scene.ParentHelper.getTraversalEngine, com.sun.javafx.scene.traversal.ParentTraversalEngine.canTraverse, com.sun.javafx.scene.traversal.ParentTraversalEngine.selectFirst, javafx.scene.Parent.getChildrenUnmodifiable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.Node getLastTargetNode(javafx.scene.Parent arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.javafx.scene.traversal.TabOrderHelper.isDisabledOrInvisible, com.sun.javafx.scene.ParentHelper.getTraversalEngine, com.sun.javafx.scene.traversal.ParentTraversalEngine.canTraverse, com.sun.javafx.scene.traversal.ParentTraversalEngine.selectLast, javafx.scene.Parent.getChildrenUnmodifiable и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
