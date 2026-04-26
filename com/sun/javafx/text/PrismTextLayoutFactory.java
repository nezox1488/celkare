package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/PrismTextLayoutFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrismTextLayoutFactory implements com.sun.javafx.scene.text.TextLayoutFactory {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.text.PrismTextLayout reusableTL;
    private static boolean inUse;
    private static final com.sun.javafx.text.PrismTextLayoutFactory factory;

    // ========== МЕТОДЫ ==========

    private PrismTextLayoutFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.scene.text.TextLayout createLayout() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.scene.text.TextLayout getLayout() {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.<init>, com.sun.javafx.text.PrismTextLayout.setAlignment, com.sun.javafx.text.PrismTextLayout.setWrapWidth, com.sun.javafx.text.PrismTextLayout.setDirection, com.sun.javafx.text.PrismTextLayout.setContent и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayoutFactory.inUse, com.sun.javafx.text.PrismTextLayoutFactory.reusableTL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void disposeLayout(com.sun.javafx.scene.text.TextLayout arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.PrismTextLayoutFactory.reusableTL, com.sun.javafx.text.PrismTextLayoutFactory.inUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.text.PrismTextLayoutFactory getFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.text.PrismTextLayoutFactory.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
