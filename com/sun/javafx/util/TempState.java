package com.sun.javafx.util;

// Декомпилировано с демаппингом из: com/sun/javafx/util/TempState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class TempState {

    // ========== ПОЛЯ ==========
    public com.sun.javafx.geom.BaseBounds bounds;
    public final com.sun.javafx.geom.transform.BaseTransform pickTx;
    public final com.sun.javafx.geom.transform.Affine3D leafTx;
    public final com.sun.javafx.geom.Point2D point;
    public final com.sun.javafx.geom.Vec3d vec3d;
    public final com.sun.javafx.geom.transform.GeneralTransform3D projViewTx;
    public final com.sun.javafx.geom.transform.Affine3D tempTx;
    private static final java.lang.ThreadLocal tempStateRef;

    // ========== МЕТОДЫ ==========

    private TempState() {
        // Байткод инструкций: 47
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.Vec3d.<init>
        // Доступ к полям: com.sun.javafx.util.TempState.bounds, com.sun.javafx.util.TempState.pickTx, com.sun.javafx.util.TempState.leafTx, com.sun.javafx.util.TempState.point, com.sun.javafx.util.TempState.vec3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.util.TempState getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: com.sun.javafx.util.TempState.tempStateRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
