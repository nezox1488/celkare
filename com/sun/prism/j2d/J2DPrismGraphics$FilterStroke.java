package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DPrismGraphics$FilterStroke.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class J2DPrismGraphics$FilterStroke implements java.awt.Stroke {

    // ========== ПОЛЯ ==========
    protected java.awt.BasicStroke stroke;
    static final double CtrlVal = 0.5522847498307933;

    // ========== МЕТОДЫ ==========

    J2DPrismGraphics$FilterStroke(java.awt.BasicStroke arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPrismGraphics$FilterStroke.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.awt.Shape makeStrokedRect(java.awt.geom.Rectangle2D arg0);

    protected abstract java.awt.Shape makeStrokedShape(java.awt.Shape arg0);

    public java.awt.Shape createStrokedShape(java.awt.Shape arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics$FilterStroke.makeStrokedRect, com.sun.prism.j2d.J2DPrismGraphics$FilterStroke.makeStrokedShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.awt.geom.Point2D cornerArc(java.awt.geom.GeneralPath arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 10
        // Числовые константы: 0.5
        // Вызовы методов: com.sun.prism.j2d.J2DPrismGraphics$FilterStroke.cornerArc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.awt.geom.Point2D cornerArc(java.awt.geom.GeneralPath arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 68
        // Числовые константы: 0.5522847498307933, 0.5522847498307933, 0.5522847498307933, 0.5522847498307933
        // Вызовы методов: java.awt.geom.GeneralPath.curveTo, com.sun.prism.j2d.J2DPrismGraphics$FilterStroke.eval, java.awt.geom.Point2D$Float.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float eval(float arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 48
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
