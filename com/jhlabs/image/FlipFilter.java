package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/FlipFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FlipFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    public static final int FLIP_H = 1;
    public static final int FLIP_V = 2;
    public static final int FLIP_HV = 3;
    public static final int FLIP_90CW = 4;
    public static final int FLIP_90CCW = 5;
    public static final int FLIP_180 = 6;
    private int operation;
    private int width;
    private int height;
    private int newWidth;
    private int newHeight;

    // ========== МЕТОДЫ ==========

    public FlipFilter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.jhlabs.image.FlipFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlipFilter(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.FlipFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOperation(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FlipFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOperation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FlipFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 243
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, com.jhlabs.image.FlipFilter.getRGB и другие...
        // Доступ к полям: com.jhlabs.image.FlipFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 24
        // Строковые константы: "Flip Horizontal", "Flip Vertical", "Flip Diagonal" и еще 4
        // Доступ к полям: com.jhlabs.image.FlipFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
