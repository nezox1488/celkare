package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/EmbossFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EmbossFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private static final float pixelScale = 255.9;
    private float azimuth;
    private float elevation;
    private boolean emboss;
    private float width45;

    // ========== МЕТОДЫ ==========

    public EmbossFilter() {
        // Байткод инструкций: 15
        // Числовые константы: 2.3561945, 0.5235988, 3.0
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.EmbossFilter.azimuth, com.jhlabs.image.EmbossFilter.elevation, com.jhlabs.image.EmbossFilter.emboss, com.jhlabs.image.EmbossFilter.width45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAzimuth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.EmbossFilter.azimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAzimuth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.EmbossFilter.azimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setElevation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.EmbossFilter.elevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getElevation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.EmbossFilter.elevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBumpHeight(float arg0) {
        // Байткод инструкций: 6
        // Числовые константы: 3.0
        // Доступ к полям: com.jhlabs.image.EmbossFilter.width45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBumpHeight() {
        // Байткод инструкций: 5
        // Числовые константы: 3.0
        // Доступ к полям: com.jhlabs.image.EmbossFilter.width45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setEmboss(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.EmbossFilter.emboss
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getEmboss() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.EmbossFilter.emboss
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 327
        // Числовые константы: 255.89999389648438, 255.89999389648438, 255.89999389648438, 1530.0, -16777216 и еще 1
        // Вызовы методов: com.jhlabs.image.PixelUtils.brightness, java.lang.Math.cos, java.lang.Math.sin, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.jhlabs.image.EmbossFilter.azimuth, com.jhlabs.image.EmbossFilter.elevation, com.jhlabs.image.EmbossFilter.width45, com.jhlabs.image.EmbossFilter.emboss
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Emboss..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
