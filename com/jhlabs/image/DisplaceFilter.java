package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DisplaceFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DisplaceFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float amount;
    private java.awt.image.BufferedImage displacementMap;
    private int[] xmap;
    private int[] ymap;
    private int field91;
    private int field92;

    // ========== МЕТОДЫ ==========

    public DisplaceFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.amount, com.jhlabs.image.DisplaceFilter.displacementMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDisplacementMap(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.displacementMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getDisplacementMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.displacementMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 274
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.DisplaceFilter.getRGB, com.jhlabs.image.TransformFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.displacementMap, com.jhlabs.image.DisplaceFilter.dw, com.jhlabs.image.DisplaceFilter.dh, com.jhlabs.image.DisplaceFilter.xmap, com.jhlabs.image.DisplaceFilter.ymap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 48
        // Доступ к полям: com.jhlabs.image.DisplaceFilter.dh, com.jhlabs.image.DisplaceFilter.dw, com.jhlabs.image.DisplaceFilter.amount, com.jhlabs.image.DisplaceFilter.xmap, com.jhlabs.image.DisplaceFilter.ymap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Displace..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
