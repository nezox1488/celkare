package com.sun.javafx.image.impl;

// Декомпилировано с демаппингом из: com/sun/javafx/image/impl/ByteIndexed$Getter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ByteIndexed$Getter implements com.sun.javafx.image.BytePixelGetter {

    // ========== ПОЛЯ ==========
    javafx.scene.image.PixelFormat theFormat;
    private int[] precolors;
    private int[] nonprecolors;

    // ========== МЕТОДЫ ==========

    ByteIndexed$Getter(javafx.scene.image.PixelFormat arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.image.impl.ByteIndexed$Getter.theFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int[] getPreColors() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPreColors
        // Доступ к полям: com.sun.javafx.image.impl.ByteIndexed$Getter.precolors, com.sun.javafx.image.impl.ByteIndexed$Getter.theFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] getNonPreColors() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getNonPreColors
        // Доступ к полям: com.sun.javafx.image.impl.ByteIndexed$Getter.nonprecolors, com.sun.javafx.image.impl.ByteIndexed$Getter.theFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.image.AlphaType getAlphaType() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.image.PixelFormat.isPremultiplied
        // Доступ к полям: com.sun.javafx.image.impl.ByteIndexed$Getter.theFormat, com.sun.javafx.image.AlphaType.PREMULTIPLIED, com.sun.javafx.image.AlphaType.NONPREMULTIPLIED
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
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.image.impl.ByteIndexed$Getter.getNonPreColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgbPre(byte[] arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.image.impl.ByteIndexed$Getter.getPreColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.image.impl.ByteIndexed$Getter.getNonPreColors, java.nio.ByteBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgbPre(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.image.impl.ByteIndexed$Getter.getPreColors, java.nio.ByteBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgbPre(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.image.impl.ByteIndexed$Getter.getArgbPre
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getArgb(java.nio.Buffer arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.image.impl.ByteIndexed$Getter.getArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
