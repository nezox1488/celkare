package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGShape.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class NGShape extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private com.sun.prism.RTTexture cached3D;
    private double cachedW;
    private double cachedH;
    protected com.sun.prism.paint.Paint fillPaint;
    protected com.sun.prism.paint.Paint drawPaint;
    protected com.sun.prism.BasicStroke drawStroke;
    protected com.sun.javafx.sg.prism.NGShape$Mode mode;
    protected com.sun.prism.shape.ShapeRep shapeRep;
    private boolean smooth;
    static final double THRESHOLD = 0.00390625;

    // ========== МЕТОДЫ ==========

    public NGShape() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGShape.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMode(com.sun.javafx.sg.prism.NGShape$Mode arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGShape$Mode getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSmooth(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.visualsChanged
        // Доступ к полям: com.sun.prism.impl.PrismSettings.forceNonAntialiasedShape, com.sun.javafx.sg.prism.NGShape.smooth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSmooth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.smooth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setFillPaint(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.paint.Paint.isMutable, com.sun.javafx.sg.prism.NGShape.visualsChanged, com.sun.javafx.sg.prism.NGShape.invalidateOpaqueRegion
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.paint.Paint getFillPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDrawPaint(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.paint.Paint.isMutable, com.sun.javafx.sg.prism.NGShape.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.drawPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDrawStroke(com.sun.prism.BasicStroke arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.drawStroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDrawStroke(float arg0, javafx.scene.shape.StrokeType arg1, javafx.scene.shape.StrokeLineCap arg2, javafx.scene.shape.StrokeLineJoin arg3, float arg4, float[] arg5, float arg6) {
        // Байткод инструкций: 95
        // Вызовы методов: com.sun.prism.BasicStroke.<init>, com.sun.prism.BasicStroke.set, com.sun.javafx.sg.prism.NGShape.geometryChanged и другие...
        // Доступ к полям: javafx.scene.shape.StrokeType.CENTERED, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeLineCap.BUTT, javafx.scene.shape.StrokeLineCap.SQUARE, javafx.scene.shape.StrokeLineJoin.BEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.javafx.geom.Shape getShape();

    protected com.sun.prism.shape.ShapeRep createShapeRep(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.createPathRep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void visualsChanged() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.visualsChanged, com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.cached3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double hypot(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 221
        // Числовые константы: 0.00390625
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMzx и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.mode, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGShape.contentBounds, com.sun.javafx.sg.prism.NGShape.cached3D, com.sun.javafx.sg.prism.NGShape.cachedW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent2D(com.sun.prism.Graphics arg0, boolean arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.prism.Graphics.isAntialiasedShape, com.sun.javafx.sg.prism.NGShape.isSmooth, com.sun.prism.Graphics.setAntialiasedShape, com.sun.javafx.sg.prism.NGShape.createShapeRep, com.sun.javafx.sg.prism.NGShape.getShape и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.shapeRep, com.sun.javafx.sg.prism.NGShape.mode, com.sun.javafx.sg.prism.NGShape$Mode.STROKE, com.sun.javafx.sg.prism.NGShape.fillPaint, com.sun.javafx.sg.prism.NGShape.contentBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.mode, com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.Shape getStrokeShape() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.getShape, com.sun.prism.BasicStroke.createStrokedShape
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.drawStroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void geometryChanged() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.geometryChanged, com.sun.prism.shape.ShapeRep.invalidate, com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape.shapeRep, com.sun.prism.shape.ShapeRep$InvalidationType.LOCATION_AND_GEOMETRY, com.sun.javafx.sg.prism.NGShape.cached3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOpaqueRegion() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.getMode, com.sun.javafx.sg.prism.NGShape.getFillPaint, com.sun.javafx.sg.prism.NGNode.hasOpaqueRegion, com.sun.prism.paint.Paint.isOpaque
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.FILL, com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
