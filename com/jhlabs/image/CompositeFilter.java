package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CompositeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompositeFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private java.awt.Composite composite;
    private java.awt.geom.AffineTransform transform;

    // ========== МЕТОДЫ ==========

    public CompositeFilter() {
        // Байткод инструкций: 3
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompositeFilter(java.awt.Composite arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.CompositeFilter.composite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompositeFilter(java.awt.Composite arg0, java.awt.geom.AffineTransform arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.CompositeFilter.composite, com.jhlabs.image.CompositeFilter.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setComposite(java.awt.Composite arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CompositeFilter.composite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.Composite getComposite() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CompositeFilter.composite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTransform(java.awt.geom.AffineTransform arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CompositeFilter.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.geom.AffineTransform getTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CompositeFilter.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.jhlabs.image.CompositeFilter.createCompatibleDestImage, java.awt.image.BufferedImage.createGraphics, java.awt.Graphics2D.setRenderingHint, java.awt.Graphics2D.setComposite, java.awt.Graphics2D.drawRenderedImage
        // Доступ к полям: java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON, java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_BILINEAR, com.jhlabs.image.CompositeFilter.composite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Composite"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
