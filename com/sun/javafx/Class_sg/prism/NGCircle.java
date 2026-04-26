package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCircle.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGCircle extends com.sun.javafx.sg.prism.NGShape {

    // ========== ПОЛЯ ==========
    static final float HALF_SQRT_HALF = 0.353;
    private com.sun.javafx.geom.Ellipse2D ellipse;
    private float field133;
    private float field134;

    // ========== МЕТОДЫ ==========

    public NGCircle() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.<init>, com.sun.javafx.geom.Ellipse2D.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGCircle.ellipse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateCircle(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.sg.prism.NGCircle.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGCircle.ellipse, com.sun.javafx.geom.Ellipse2D.x, com.sun.javafx.geom.Ellipse2D.y, com.sun.javafx.geom.Ellipse2D.width, com.sun.javafx.geom.Ellipse2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGCircle.ellipse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean supportsOpaqueRegions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOpaqueRegion() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.hasOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGCircle.ellipse, com.sun.javafx.geom.Ellipse2D.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.RectBounds computeOpaqueRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 28
        // Числовые константы: 0.353
        // Вызовы методов: com.sun.javafx.geom.RectBounds.deriveWithNewBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGCircle.ellipse, com.sun.javafx.geom.Ellipse2D.width, com.sun.javafx.sg.prism.NGCircle.cx, com.sun.javafx.sg.prism.NGCircle.cy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.prism.shape.ShapeRep createShapeRep(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.createEllipseRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
