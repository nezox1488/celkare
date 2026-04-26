package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGLine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGLine extends com.sun.javafx.sg.prism.NGShape {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.Line2D line;

    // ========== МЕТОДЫ ==========

    public NGLine() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.<init>, com.sun.javafx.geom.Line2D.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGLine.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateLine(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.sg.prism.NGLine.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGLine.line, com.sun.javafx.geom.Line2D.x1, com.sun.javafx.geom.Line2D.y1, com.sun.javafx.geom.Line2D.x2, com.sun.javafx.geom.Line2D.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent2D(com.sun.prism.Graphics arg0, boolean arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.prism.BasicStroke.getLineWidth, com.sun.prism.BasicStroke.getType, com.sun.prism.Graphics.setPaint, com.sun.prism.Graphics.setStroke, com.sun.prism.Graphics.drawLine
        // Доступ к полям: com.sun.javafx.sg.prism.NGLine.mode, com.sun.javafx.sg.prism.NGShape$Mode.STROKE, com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL, com.sun.javafx.sg.prism.NGLine.drawStroke, com.sun.javafx.sg.prism.NGLine.drawPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGLine.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
