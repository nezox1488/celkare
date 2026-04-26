package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/OffsetFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class OffsetFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private int width;
    private int height;
    private int xOffset;
    private int yOffset;
    private boolean wrap;

    // ========== МЕТОДЫ ==========

    public OffsetFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.OffsetFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OffsetFilter(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.OffsetFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.OffsetFilter.xOffset, com.jhlabs.image.OffsetFilter.yOffset, com.jhlabs.image.OffsetFilter.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setXOffset(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.OffsetFilter.xOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getXOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.OffsetFilter.xOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setYOffset(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.OffsetFilter.yOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getYOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.OffsetFilter.yOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWrap(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.OffsetFilter.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getWrap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.OffsetFilter.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 51
        // Доступ к полям: com.jhlabs.image.OffsetFilter.wrap, com.jhlabs.image.OffsetFilter.width, com.jhlabs.image.OffsetFilter.xOffset, com.jhlabs.image.OffsetFilter.height, com.jhlabs.image.OffsetFilter.yOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.TransformFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.OffsetFilter.width, com.jhlabs.image.OffsetFilter.height, com.jhlabs.image.OffsetFilter.wrap, com.jhlabs.image.OffsetFilter.xOffset, com.jhlabs.image.OffsetFilter.yOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Offset..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
