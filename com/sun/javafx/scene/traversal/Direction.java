package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/Direction.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final enum Direction extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.sun.javafx.scene.traversal.Direction UP;
    public static final com.sun.javafx.scene.traversal.Direction DOWN;
    public static final com.sun.javafx.scene.traversal.Direction LEFT;
    public static final com.sun.javafx.scene.traversal.Direction RIGHT;
    public static final com.sun.javafx.scene.traversal.Direction NEXT;
    public static final com.sun.javafx.scene.traversal.Direction NEXT_IN_LINE;
    public static final com.sun.javafx.scene.traversal.Direction PREVIOUS;
    private final boolean forward;
    private static final com.sun.javafx.scene.traversal.Direction[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.scene.traversal.Direction[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.sun.javafx.scene.traversal.Direction;.clone
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.scene.traversal.Direction valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Direction(java.lang.String arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isForward() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.scene.traversal.Direction getDirectionForNodeOrientation(javafx.geometry.NodeOrientation arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.scene.traversal.Direction.ordinal
        // Доступ к полям: javafx.geometry.NodeOrientation.RIGHT_TO_LEFT, com.sun.javafx.scene.traversal.Direction$1.$SwitchMap$com$sun$javafx$scene$traversal$Direction, com.sun.javafx.scene.traversal.Direction.RIGHT, com.sun.javafx.scene.traversal.Direction.LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.scene.traversal.Direction[] $values() {
        // Байткод инструкций: 31
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.UP, com.sun.javafx.scene.traversal.Direction.DOWN, com.sun.javafx.scene.traversal.Direction.LEFT, com.sun.javafx.scene.traversal.Direction.RIGHT, com.sun.javafx.scene.traversal.Direction.NEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
