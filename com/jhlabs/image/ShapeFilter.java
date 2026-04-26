package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ShapeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ShapeFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    public static final int LINEAR = 0;
    public static final int CIRCLE_UP = 1;
    public static final int CIRCLE_DOWN = 2;
    public static final int SMOOTH = 3;
    private float factor;
    protected com.jhlabs.image.Colormap colormap;
    private boolean useAlpha;
    private boolean invert;
    private boolean merge;
    private int type;
    private static final int one = 41;
    private static final int sqrt2;
    private static final int sqrt5;

    // ========== МЕТОДЫ ==========

    public ShapeFilter() {
        // Байткод инструкций: 20
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.image.LinearColormap.<init>
        // Доступ к полям: com.jhlabs.image.ShapeFilter.factor, com.jhlabs.image.ShapeFilter.useAlpha, com.jhlabs.image.ShapeFilter.invert, com.jhlabs.image.ShapeFilter.merge, com.jhlabs.image.ShapeFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFactor(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShapeFilter.factor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFactor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShapeFilter.factor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShapeFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShapeFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUseAlpha(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShapeFilter.useAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getUseAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShapeFilter.useAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setType(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShapeFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShapeFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setInvert(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShapeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getInvert() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShapeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMerge(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShapeFilter.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getMerge() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShapeFilter.merge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: com.jhlabs.image.ShapeFilter.makeMap, com.jhlabs.image.ShapeFilter.distanceMap, com.jhlabs.image.ShapeFilter.applyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int distanceMap(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 146
        // Вызовы методов: com.jhlabs.image.ShapeFilter.setEdgeValue, com.jhlabs.image.ShapeFilter.setValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void makeMap(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 51
        // Вызовы методов: com.jhlabs.image.PixelUtils.brightness и другие...
        // Доступ к полям: com.jhlabs.image.ShapeFilter.useAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void applyMap(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 283
        // Числовые константы: 255.0, -16777216, 16711680, 65280
        // Вызовы методов: com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.circleUp, com.jhlabs.image.ImageMath.circleDown, com.jhlabs.image.ImageMath.smoothStep, com.jhlabs.image.Colormap.getColor и другие...
        // Доступ к полям: com.jhlabs.image.ShapeFilter.factor, com.jhlabs.image.ShapeFilter.type, com.jhlabs.image.ShapeFilter.colormap, com.jhlabs.image.ShapeFilter.useAlpha, com.jhlabs.image.ShapeFilter.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int setEdgeValue(int arg0, int arg1, int[] arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 292
        // Доступ к полям: com.jhlabs.image.ShapeFilter.sqrt2, com.jhlabs.image.ShapeFilter.sqrt5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setValue(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 246
        // Доступ к полям: com.jhlabs.image.ShapeFilter.sqrt2, com.jhlabs.image.ShapeFilter.sqrt5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Shapeburst..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
