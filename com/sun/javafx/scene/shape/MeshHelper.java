package com.sun.javafx.scene.shape;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/shape/MeshHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class MeshHelper {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.scene.shape.MeshHelper$MeshAccessor meshAccessor;

    // ========== МЕТОДЫ ==========

    protected MeshHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.scene.shape.MeshHelper getHelper(javafx.scene.shape.Mesh arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.shape.MeshHelper$MeshAccessor.getHelper
        // Доступ к полям: com.sun.javafx.scene.shape.MeshHelper.meshAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void setHelper(javafx.scene.shape.Mesh arg0, com.sun.javafx.scene.shape.MeshHelper arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.shape.MeshHelper$MeshAccessor.setHelper
        // Доступ к полям: com.sun.javafx.scene.shape.MeshHelper.meshAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean computeIntersects(javafx.scene.shape.Mesh arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2, javafx.scene.Node arg3, javafx.scene.shape.CullFace arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.scene.shape.MeshHelper.getHelper, com.sun.javafx.scene.shape.MeshHelper.computeIntersectsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean computeIntersectsImpl(javafx.scene.shape.Mesh arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2, javafx.scene.Node arg3, javafx.scene.shape.CullFace arg4, boolean arg5);

    public static void setMeshAccessor(com.sun.javafx.scene.shape.MeshHelper$MeshAccessor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.scene.shape.MeshHelper.meshAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
