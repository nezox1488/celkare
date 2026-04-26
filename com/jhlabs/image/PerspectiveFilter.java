package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/PerspectiveFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PerspectiveFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float field95;
    private float field96;
    private float field43;
    private float field44;
    private float field93;
    private float field94;
    private float field97;
    private float field98;
    private float dx1;
    private float dy1;
    private float dx2;
    private float dy2;
    private float dx3;
    private float dy3;
    private float field60;
    private float field61;
    private float field99;
    private float field100;
    private float field68;
    private float field48;
    private float field101;
    private float field80;
    private float field102;
    private float a11;
    private float a12;
    private float a13;
    private float a21;
    private float a22;
    private float a23;
    private float a31;
    private float a32;
    private float a33;
    private boolean scaled;
    private boolean clip;

    // ========== МЕТОДЫ ==========

    public PerspectiveFilter() {
        // Байткод инструкций: 11
        // Вызовы методов: com.jhlabs.image.PerspectiveFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PerspectiveFilter(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 16
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.PerspectiveFilter.unitSquareToQuad
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClip(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getClip() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCorners(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: com.jhlabs.image.PerspectiveFilter.unitSquareToQuad
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.scaled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unitSquareToQuad(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 210
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.x0, com.jhlabs.image.PerspectiveFilter.y0, com.jhlabs.image.PerspectiveFilter.x1, com.jhlabs.image.PerspectiveFilter.y1, com.jhlabs.image.PerspectiveFilter.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadToUnitSquare(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 166
        // Вызовы методов: com.jhlabs.image.PerspectiveFilter.unitSquareToQuad и другие...
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.a22, com.jhlabs.image.PerspectiveFilter.a33, com.jhlabs.image.PerspectiveFilter.a32, com.jhlabs.image.PerspectiveFilter.a23, com.jhlabs.image.PerspectiveFilter.a13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 178
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.TransformFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.a22, com.jhlabs.image.PerspectiveFilter.a33, com.jhlabs.image.PerspectiveFilter.a32, com.jhlabs.image.PerspectiveFilter.a23, com.jhlabs.image.PerspectiveFilter.A
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 127
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, java.awt.Rectangle.getWidth, java.awt.Rectangle.getHeight, java.awt.Rectangle.<init> и другие...
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.scaled, com.jhlabs.image.PerspectiveFilter.x0, com.jhlabs.image.PerspectiveFilter.x1, com.jhlabs.image.PerspectiveFilter.x2, com.jhlabs.image.PerspectiveFilter.x3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOriginX() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.x0, com.jhlabs.image.PerspectiveFilter.x1, com.jhlabs.image.PerspectiveFilter.x2, com.jhlabs.image.PerspectiveFilter.x3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOriginY() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.y0, com.jhlabs.image.PerspectiveFilter.y1, com.jhlabs.image.PerspectiveFilter.y2, com.jhlabs.image.PerspectiveFilter.y3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.geom.Rectangle2D getBounds2D(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.Rectangle.<init>, java.awt.geom.Rectangle2D$Float.<init>, java.awt.geom.Point2D$Float.<init> и другие...
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.clip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Point2D getPoint2D(java.awt.geom.Point2D arg0, java.awt.geom.Point2D arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: java.awt.geom.Point2D$Float.<init>, java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY, java.awt.geom.Point2D.setLocation и другие...
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.a13, com.jhlabs.image.PerspectiveFilter.a23, com.jhlabs.image.PerspectiveFilter.a33, com.jhlabs.image.PerspectiveFilter.a11, com.jhlabs.image.PerspectiveFilter.a21
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 75
        // Доступ к полям: com.jhlabs.image.PerspectiveFilter.originalSpace, java.awt.Rectangle.width, com.jhlabs.image.PerspectiveFilter.A, com.jhlabs.image.PerspectiveFilter.B, com.jhlabs.image.PerspectiveFilter.C
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Perspective..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
