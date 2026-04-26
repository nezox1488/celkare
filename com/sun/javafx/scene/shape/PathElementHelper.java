package com.sun.javafx.scene.shape;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/shape/PathElementHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PathElementHelper {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.scene.shape.PathElementHelper$PathElementAccessor pathElementAccessor;

    // ========== МЕТОДЫ ==========

    protected PathElementHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.scene.shape.PathElementHelper getHelper(javafx.scene.shape.PathElement arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.shape.PathElementHelper$PathElementAccessor.getHelper
        // Доступ к полям: com.sun.javafx.scene.shape.PathElementHelper.pathElementAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void setHelper(javafx.scene.shape.PathElement arg0, com.sun.javafx.scene.shape.PathElementHelper arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.shape.PathElementHelper$PathElementAccessor.setHelper
        // Доступ к полям: com.sun.javafx.scene.shape.PathElementHelper.pathElementAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addTo(javafx.scene.shape.PathElement arg0, com.sun.javafx.geom.Path2D arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.shape.PathElementHelper.getHelper, com.sun.javafx.scene.shape.PathElementHelper.addToImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void addToImpl(javafx.scene.shape.PathElement arg0, com.sun.javafx.geom.Path2D arg1);

    public static void setPathElementAccessor(com.sun.javafx.scene.shape.PathElementHelper$PathElementAccessor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.scene.shape.PathElementHelper.pathElementAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
