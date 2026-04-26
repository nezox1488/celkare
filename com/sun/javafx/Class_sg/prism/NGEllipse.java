package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGEllipse.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGEllipse extends com.sun.javafx.sg.prism.NGShape {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.Ellipse2D ellipse;
    private float field133;
    private float field134;

    // ========== МЕТОДЫ ==========

    public NGEllipse() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.<init>, com.sun.javafx.geom.Ellipse2D.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGEllipse.ellipse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateEllipse(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.sg.prism.NGEllipse.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGEllipse.ellipse, com.sun.javafx.geom.Ellipse2D.x, com.sun.javafx.geom.Ellipse2D.width, com.sun.javafx.geom.Ellipse2D.y, com.sun.javafx.geom.Ellipse2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGEllipse.ellipse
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

    protected boolean supportsOpaqueRegions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOpaqueRegion() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.hasOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGEllipse.ellipse, com.sun.javafx.geom.Ellipse2D.width, com.sun.javafx.geom.Ellipse2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.RectBounds computeOpaqueRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 34
        // Числовые константы: 0.353, 0.353
        // Вызовы методов: com.sun.javafx.geom.RectBounds.deriveWithNewBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGEllipse.ellipse, com.sun.javafx.geom.Ellipse2D.width, com.sun.javafx.geom.Ellipse2D.height, com.sun.javafx.sg.prism.NGEllipse.cx, com.sun.javafx.sg.prism.NGEllipse.cy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
