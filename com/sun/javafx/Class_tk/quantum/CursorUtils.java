package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/CursorUtils.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class CursorUtils {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private CursorUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.glass.ui.Cursor getPlatformCursor(com.sun.javafx.cursor.CursorFrame arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.cursor.CursorFrame.getPlatformCursor, com.sun.javafx.tk.quantum.CursorUtils.createPlatformCursor, com.sun.javafx.cursor.CursorFrame.setPlatforCursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.geometry.Dimension2D getBestCursorSize(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Cursor.getBestSize, javafx.geometry.Dimension2D.<init>
        // Доступ к полям: com.sun.glass.ui.Size.width, com.sun.glass.ui.Size.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.glass.ui.Cursor createPlatformCursor(com.sun.javafx.cursor.CursorFrame arg0) {
        // Байткод инструкций: 113
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.javafx.cursor.CursorFrame.getCursorType, com.sun.javafx.cursor.CursorType.ordinal, com.sun.glass.ui.Application.createCursor, com.sun.javafx.tk.quantum.CursorUtils.createPlatformImageCursor и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.CursorUtils$1.$SwitchMap$com$sun$javafx$cursor$CursorType, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.glass.ui.Cursor createPlatformImageCursor(com.sun.javafx.cursor.ImageCursorFrame arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.cursor.ImageCursorFrame.getPlatformImage, com.sun.javafx.cursor.ImageCursorFrame.getHotspotX, com.sun.javafx.cursor.ImageCursorFrame.getHotspotY, com.sun.javafx.tk.quantum.CursorUtils.createPlatformImageCursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.glass.ui.Cursor createPlatformImageCursor(java.lang.Object arg0, float arg1, float arg2) {
        // Байткод инструкций: 172
        // Строковые константы: "QuantumToolkit.createImageCurs...", "QuantumToolkit.createImageCurs..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.AssertionError.<init>, com.sun.prism.Image.getHeight, com.sun.prism.Image.getWidth, com.sun.javafx.tk.quantum.CursorUtils.getBestCursorSize и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.CursorUtils.$assertionsDisabled, com.sun.javafx.tk.quantum.CursorUtils$1.$SwitchMap$com$sun$prism$PixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.glass.ui.Cursor createPlatformImageCursor(int arg0, int arg1, int arg2, int arg3, java.lang.Object arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createPixels, com.sun.glass.ui.Application.createCursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
