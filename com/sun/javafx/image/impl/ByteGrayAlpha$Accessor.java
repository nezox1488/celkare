package com.sun.javafx.image.impl;

// Декомпилировано с демаппингом из: com/sun/javafx/image/impl/ByteGrayAlpha$Accessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ByteGrayAlpha$Accessor implements com.sun.javafx.image.BytePixelAccessor {

    // ========== ПОЛЯ ==========
    static final com.sun.javafx.image.BytePixelAccessor nonpremul;
    static final com.sun.javafx.image.BytePixelAccessor premul;
    private boolean isPremult;

    // ========== МЕТОДЫ ==========

    private ByteGrayAlpha$Accessor(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.image.AlphaType getAlphaType() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult, com.sun.javafx.image.AlphaType.PREMULTIPLIED, com.sun.javafx.image.AlphaType.NONPREMULTIPLIED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumElements() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(byte[] arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.image.PixelUtils.PreToNonPre
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgbPre(byte[] arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.image.PixelUtils.NonPretoPre
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.ByteBuffer.get, com.sun.javafx.image.PixelUtils.PreToNonPre
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgbPre(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.ByteBuffer.get, com.sun.javafx.image.PixelUtils.NonPretoPre
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setArgb(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.image.PixelUtils.RgbToGray, com.sun.javafx.image.PixelUtils.NonPretoPre
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArgbPre(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.image.PixelUtils.RgbToGray, com.sun.javafx.image.PixelUtils.PreToNonPre
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArgb(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.image.PixelUtils.RgbToGray, com.sun.javafx.image.PixelUtils.NonPretoPre, java.nio.ByteBuffer.put
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArgbPre(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.image.PixelUtils.RgbToGray, com.sun.javafx.image.PixelUtils.PreToNonPre, java.nio.ByteBuffer.put
        // Доступ к полям: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.isPremult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getArgbPre(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.getArgbPre
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.getArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setArgbPre(java.nio.Buffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.setArgbPre
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setArgb(java.nio.Buffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.image.impl.ByteGrayAlpha$Accessor.setArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
