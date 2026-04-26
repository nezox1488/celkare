package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGRectangle.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGRectangle extends com.sun.javafx.sg.prism.NGShape {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.RoundRectangle2D rrect;
    static final float HALF_MINUS_HALF_SQRT_HALF = 0.14700001;
    private static final double SQRT_2;

    // ========== МЕТОДЫ ==========

    public NGRectangle() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.<init>, com.sun.javafx.geom.RoundRectangle2D.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.rrect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateRectangle(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.sg.prism.NGRectangle.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.rrect, com.sun.javafx.geom.RoundRectangle2D.x, com.sun.javafx.geom.RoundRectangle2D.y, com.sun.javafx.geom.RoundRectangle2D.width, com.sun.javafx.geom.RoundRectangle2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.rrect, com.sun.javafx.geom.RoundRectangle2D.width, com.sun.javafx.geom.RoundRectangle2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.RectBounds computeOpaqueRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 82
        // Числовые константы: 0.14700001, 0.14700001
        // Вызовы методов: com.sun.javafx.geom.RectBounds.deriveWithNewBounds, java.lang.Math.min и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.rrect, com.sun.javafx.geom.RoundRectangle2D.x, com.sun.javafx.geom.RoundRectangle2D.y, com.sun.javafx.geom.RoundRectangle2D.width, com.sun.javafx.geom.RoundRectangle2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isRounded() {
        // Байткод инструкций: 18
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.rrect, com.sun.javafx.geom.RoundRectangle2D.arcWidth, com.sun.javafx.geom.RoundRectangle2D.arcHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void renderEffect(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.sg.prism.NGRectangle.renderEffectDirectly, com.sun.javafx.sg.prism.NGShape.renderEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean renderEffectDirectly(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.sg.prism.NGRectangle.isRounded, com.sun.prism.Graphics.getExtraAlpha, com.sun.prism.paint.Color.getAlpha, com.sun.javafx.sg.prism.NGRectangle.getEffect, com.sun.javafx.sg.prism.EffectUtil.renderEffectForRectangularNode и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.mode, com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGRectangle.fillPaint, com.sun.javafx.sg.prism.NGRectangle.rrect, com.sun.javafx.geom.RoundRectangle2D.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.rrect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.prism.shape.ShapeRep createShapeRep(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.createRoundRectRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean hasRightAngleMiterAndNoDashes(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.BasicStroke.getLineJoin, com.sun.prism.BasicStroke.getMiterLimit, com.sun.prism.BasicStroke.getDashArray
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.SQRT_2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean rectContains(float arg0, float arg1, com.sun.javafx.sg.prism.NGShape arg2, com.sun.javafx.geom.RectangularShape arg3) {
        // Байткод инструкций: 280
        // Числовые константы: -1.0, -1.0, 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.RectangularShape.getWidth, com.sun.javafx.geom.RectangularShape.getHeight, com.sun.javafx.geom.RectangularShape.getX, com.sun.javafx.geom.RectangularShape.getY, com.sun.prism.BasicStroke.getType и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.mode, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGShape.drawStroke, com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean isRectClip(com.sun.javafx.geom.transform.BaseTransform arg0, boolean arg1) {
        // Байткод инструкций: 72
        // Числовые константы: -16
        // Вызовы методов: com.sun.javafx.sg.prism.NGRectangle.getClipNode, com.sun.javafx.sg.prism.NGRectangle.getEffect, com.sun.scenario.effect.Effect.reducesOpaquePixels, com.sun.javafx.sg.prism.NGRectangle.getOpacity, com.sun.javafx.sg.prism.NGRectangle.isRounded и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGRectangle.mode, com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGRectangle.fillPaint, com.sun.javafx.sg.prism.NGRectangle.TEMP_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
