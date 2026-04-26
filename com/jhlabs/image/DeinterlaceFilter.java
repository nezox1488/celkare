package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DeinterlaceFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DeinterlaceFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    public static final int EVEN = 0;
    public static final int ODD = 1;
    public static final int AVERAGE = 2;
    private int mode;

    // ========== МЕТОДЫ ==========

    public DeinterlaceFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.DeinterlaceFilter.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DeinterlaceFilter.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DeinterlaceFilter.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 268
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.DeinterlaceFilter.createCompatibleDestImage, com.jhlabs.image.DeinterlaceFilter.getRGB, com.jhlabs.image.DeinterlaceFilter.setRGB и другие...
        // Доступ к полям: com.jhlabs.image.DeinterlaceFilter.mode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Video/De-Interlace"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
