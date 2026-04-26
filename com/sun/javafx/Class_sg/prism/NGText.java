package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGText.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGText extends com.sun.javafx.sg.prism.NGShape {

    // ========== ПОЛЯ ==========
    static final com.sun.javafx.geom.transform.BaseTransform IDENT;
    private com.sun.javafx.scene.text.GlyphList[] runs;
    private float layoutX;
    private float layoutY;
    private com.sun.javafx.font.PGFont font;
    private int fontSmoothingType;
    private boolean underline;
    private boolean strikethrough;
    private java.lang.Object selectionPaint;
    private int selectionStart;
    private int selectionEnd;
    private static double EPSILON;
    private com.sun.javafx.font.FontStrike fontStrike;
    private com.sun.javafx.font.FontStrike identityStrike;
    private double[] strikeMat;
    private boolean drawingEffect;
    private static int FILL;
    private static int SHAPE_FILL;
    private static int TEXT;
    private static int DECORATION;

    // ========== МЕТОДЫ ==========

    public NGText() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.fontStrike, com.sun.javafx.sg.prism.NGText.identityStrike, com.sun.javafx.sg.prism.NGText.strikeMat, com.sun.javafx.sg.prism.NGText.drawingEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGlyphs(java.lang.Object[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.runs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLayoutLocation(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.layoutX, com.sun.javafx.sg.prism.NGText.layoutY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFont(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.equals, com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.font, com.sun.javafx.sg.prism.NGText.fontStrike, com.sun.javafx.sg.prism.NGText.identityStrike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFontSmoothingType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.fontSmoothingType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUnderline(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.underline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStrikethrough(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.strikethrough
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSelection(int arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.selectionPaint, com.sun.javafx.sg.prism.NGText.selectionStart, com.sun.javafx.sg.prism.NGText.selectionEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.geom.BaseBounds computePadding(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.fontSmoothingType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.font.FontStrike getStrike(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 156
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.getMode, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.font.FontStrike.getAAMode, com.sun.javafx.font.PGFont.getStrike, com.sun.javafx.font.FontStrike.getSize и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.fontSmoothingType, com.sun.javafx.sg.prism.NGShape$Mode.STROKE_FILL, com.sun.javafx.sg.prism.NGText.identityStrike, com.sun.javafx.sg.prism.NGText.font, com.sun.javafx.sg.prism.NGText.IDENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 131
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.sg.prism.NGText.getStrike, com.sun.javafx.scene.text.GlyphList.getLocation, com.sun.javafx.geom.transform.BaseTransform.getTranslateInstance, com.sun.javafx.font.FontStrike.getOutline и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.runs, com.sun.javafx.sg.prism.NGText.IDENT, com.sun.javafx.geom.Point2D.x, com.sun.javafx.sg.prism.NGText.layoutX, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void renderEffect(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.sg.prism.NGShape.renderEffect
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.drawingEffect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent2D(com.sun.prism.Graphics arg0, boolean arg1) {
        // Байткод инструкций: 173
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.sg.prism.NGText.getStrike, com.sun.javafx.font.FontStrike.getAAMode, com.sun.prism.paint.Paint.isProportional, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.mode, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, com.sun.javafx.sg.prism.NGText.runs, com.sun.javafx.sg.prism.NGText.fillPaint, com.sun.javafx.sg.prism.NGText.drawPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderText(com.sun.prism.Graphics arg0, com.sun.javafx.font.FontStrike arg1, com.sun.javafx.geom.BaseBounds arg2, com.sun.prism.paint.Color arg3, int arg4) {
        // Байткод инструкций: 248
        // Вызовы методов: com.sun.javafx.text.TextRun.getLineBounds, com.sun.javafx.text.TextRun.getLocation, com.sun.javafx.geom.BaseBounds.getMaxY, com.sun.javafx.geom.RectBounds.getHeight, com.sun.javafx.geom.BaseBounds.getMinY и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGText.runs, com.sun.javafx.geom.Point2D.x, com.sun.javafx.sg.prism.NGText.layoutX, com.sun.javafx.geom.Point2D.y, com.sun.javafx.sg.prism.NGText.layoutY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
