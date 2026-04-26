package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGPath.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGPath extends com.sun.javafx.sg.prism.NGShape {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.Path2D field12;

    // ========== МЕТОДЫ ==========

    public NGPath() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.<init>, com.sun.javafx.geom.Path2D.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.Path2D.reset
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.sg.prism.NGPath.geometryChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int toWindingRule(javafx.scene.shape.FillRule arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFillRule(javafx.scene.shape.FillRule arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.sg.prism.NGPath.toWindingRule, com.sun.javafx.geom.Path2D.setWindingRule
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCurrentX() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Path2D.getCurrentPoint
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p, com.sun.javafx.geom.Point2D.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getCurrentY() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Path2D.getCurrentPoint
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void addClosePath() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.Path2D.closePath
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMoveTo(float arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Path2D.moveTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addLineTo(float arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Path2D.lineTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addQuadTo(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Path2D.quadTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addCubicTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.Path2D.curveTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addArcTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.geom.Arc2D.<init>, com.sun.javafx.geom.Arc2D.getCenterX, com.sun.javafx.geom.Arc2D.getCenterY, com.sun.javafx.geom.transform.BaseTransform.getRotateInstance, com.sun.javafx.geom.Arc2D.getPathIterator
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Path2D getGeometry() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean acceptsPath2dOnUpdate() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void updateWithPath2d(com.sun.javafx.geom.Path2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Path2D.setTo, com.sun.javafx.sg.prism.NGPath.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGPath.p
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
