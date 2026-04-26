package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/LocalClipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class LocalClipboard implements com.sun.javafx.tk.TKClipboard {

    // ========== ПОЛЯ ==========
    private final java.util.Map values;

    // ========== МЕТОДЫ ==========

    public LocalClipboard() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.javafx.tk.LocalClipboard.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSecurityContext(java.security.AccessControlContext arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getContentTypes() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.keySet, java.util.HashSet.<init>, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.sun.javafx.tk.LocalClipboard.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean putContent(javafx.util.Pair[] arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "Clipboard.putContent: null dat...", "Clipboard.putContent: null dat..."
        // Вызовы методов: javafx.util.Pair.getKey, java.lang.NullPointerException.<init>, javafx.util.Pair.getValue, java.util.Map.clear, java.util.Map.put и другие...
        // Доступ к полям: com.sun.javafx.tk.LocalClipboard.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getContent(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.sun.javafx.tk.LocalClipboard.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasContent(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.sun.javafx.tk.LocalClipboard.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getTransferModes() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDragView(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragViewOffsetX(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragViewOffsetY(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.Image getDragView() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDragViewOffsetX() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDragViewOffsetY() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
