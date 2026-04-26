package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/GradientFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class GradientFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    public static final int LINEAR = 0;
    public static final int BILINEAR = 1;
    public static final int RADIAL = 2;
    public static final int CONICAL = 3;
    public static final int BICONICAL = 4;
    public static final int SQUARE = 5;
    public static final int INT_LINEAR = 0;
    public static final int INT_CIRCLE_UP = 1;
    public static final int INT_CIRCLE_DOWN = 2;
    public static final int INT_SMOOTH = 3;
    private float angle;
    private int color1;
    private int color2;
    private java.awt.Point field18;
    private java.awt.Point field19;
    private boolean repeat;
    private float field43;
    private float field44;
    private float field1;
    private float field90;
    private com.jhlabs.image.Colormap colormap;
    private int type;
    private int interpolation;
    private int paintMode;

    // ========== МЕТОДЫ ==========

    public GradientFilter() {
        // Байткод инструкций: 38
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>, java.awt.Point.<init>
        // Доступ к полям: com.jhlabs.image.GradientFilter.angle, com.jhlabs.image.GradientFilter.color1, com.jhlabs.image.GradientFilter.color2, com.jhlabs.image.GradientFilter.p1, com.jhlabs.image.GradientFilter.p2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GradientFilter(java.awt.Point arg0, java.awt.Point arg1, int arg2, int arg3, boolean arg4, int arg5, int arg6) {
        // Байткод инструкций: 66
        // Числовые константы: -16777216
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>, java.awt.Point.<init>, com.jhlabs.image.LinearColormap.<init> и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.angle, com.jhlabs.image.GradientFilter.color1, com.jhlabs.image.GradientFilter.color2, com.jhlabs.image.GradientFilter.p1, com.jhlabs.image.GradientFilter.p2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPoint1(java.awt.Point arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientFilter.p1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.Point getPoint1() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.p1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPoint2(java.awt.Point arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientFilter.p2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.Point getPoint2() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.p2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setType(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setInterpolation(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getInterpolation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 21
        // Числовые константы: 64.0, 64.0
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin, java.awt.Point.<init>
        // Доступ к полям: com.jhlabs.image.GradientFilter.angle, com.jhlabs.image.GradientFilter.p2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPaintMode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.GradientFilter.paintMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPaintMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.GradientFilter.paintMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 191
        // Числовые константы: 1.4E-45
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.GradientFilter.createCompatibleDestImage, com.jhlabs.image.GradientFilter.getRGB, com.jhlabs.image.GradientFilter.linearGradient и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.p1, java.awt.Point.x, com.jhlabs.image.GradientFilter.p2, com.jhlabs.image.GradientFilter.type, java.awt.Point.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void repeatGradient(int[] arg0, int arg1, int arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 65
        // Вызовы методов: com.jhlabs.image.ImageMath.triangle, com.jhlabs.image.GradientFilter.map, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.ImageMath.mod, com.jhlabs.image.PixelUtils.combinePixels и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.type, com.jhlabs.image.GradientFilter.colormap, com.jhlabs.image.GradientFilter.paintMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void singleGradient(int[] arg0, int arg1, int arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 137
        // Вызовы методов: com.jhlabs.image.Colormap.getColor, com.jhlabs.image.PixelUtils.combinePixels, com.jhlabs.image.ImageMath.triangle, com.jhlabs.image.GradientFilter.map и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.colormap, com.jhlabs.image.GradientFilter.paintMode, com.jhlabs.image.GradientFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void linearGradient(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: com.jhlabs.image.GradientFilter.repeatGradient, com.jhlabs.image.GradientFilter.singleGradient
        // Доступ к полям: com.jhlabs.image.GradientFilter.x1, com.jhlabs.image.GradientFilter.dx, com.jhlabs.image.GradientFilter.y1, com.jhlabs.image.GradientFilter.dy, com.jhlabs.image.GradientFilter.repeat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void radialGradient(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 85
        // Вызовы методов: com.jhlabs.image.GradientFilter.distance, com.jhlabs.image.GradientFilter.map, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.PixelUtils.combinePixels и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.p2, java.awt.Point.x, com.jhlabs.image.GradientFilter.p1, java.awt.Point.y, com.jhlabs.image.GradientFilter.repeat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void squareGradient(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.max, com.jhlabs.image.GradientFilter.map, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.PixelUtils.combinePixels и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.p2, java.awt.Point.x, com.jhlabs.image.GradientFilter.p1, java.awt.Point.y, com.jhlabs.image.GradientFilter.repeat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void conicalGradient(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 85
        // Числовые константы: 6.2831855
        // Вызовы методов: java.lang.Math.atan2, com.jhlabs.image.ImageMath.triangle, com.jhlabs.image.GradientFilter.map, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.PixelUtils.combinePixels и другие...
        // Доступ к полям: com.jhlabs.image.GradientFilter.p2, java.awt.Point.x, com.jhlabs.image.GradientFilter.p1, java.awt.Point.y, com.jhlabs.image.GradientFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float map(float arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.circleUp, com.jhlabs.image.ImageMath.circleDown, com.jhlabs.image.ImageMath.smoothStep
        // Доступ к полям: com.jhlabs.image.GradientFilter.repeat, com.jhlabs.image.GradientFilter.interpolation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float distance(float arg0, float arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Other/Gradient Fill..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
