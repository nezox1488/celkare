package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/CascadingStyle.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CascadingStyle implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private final javafx.css.Style style;
    private final java.util.Set pseudoClasses;
    private final int specificity;
    private final int ordinal;
    private final boolean skinProp;

    // ========== МЕТОДЫ ==========

    public javafx.css.Style getStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CascadingStyle(javafx.css.Style arg0, java.util.Set arg1, int arg2, int arg3) {
        // Байткод инструкций: 22
        // Строковые константы: "-fx-skin"
        // Вызовы методов: java.lang.Object.<init>, javafx.css.Style.getDeclaration, javafx.css.Declaration.getProperty, java.lang.String.equals
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style, com.sun.javafx.css.CascadingStyle.pseudoClasses, com.sun.javafx.css.CascadingStyle.specificity, com.sun.javafx.css.CascadingStyle.ordinal, com.sun.javafx.css.CascadingStyle.skinProp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CascadingStyle(javafx.css.Declaration arg0, javafx.css.Match arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.css.Match.getSelector, javafx.css.Style.<init>, javafx.css.Match.getPseudoClasses, javafx.css.Match.getSpecificity, com.sun.javafx.css.CascadingStyle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getProperty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.css.Style.getDeclaration, javafx.css.Declaration.getProperty
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Selector getSelector() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.css.Style.getSelector
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Rule getRule() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.css.Style.getDeclaration, javafx.css.Declaration.getRule
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.StyleOrigin getOrigin() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.css.CascadingStyle.getRule, javafx.css.Rule.getOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.ParsedValue getParsedValue() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.css.Style.getDeclaration, javafx.css.Declaration.getParsedValue
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.css.CascadingStyle.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Object.getClass, com.sun.javafx.css.CascadingStyle.getProperty, java.lang.String.equals, java.util.Set.containsAll и другие...
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.pseudoClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.css.CascadingStyle.getProperty, java.lang.String.hashCode, java.util.Set.hashCode
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.pseudoClasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(com.sun.javafx.css.CascadingStyle arg0) {
        // Байткод инструкций: 126
        // Вызовы методов: javafx.css.Style.getDeclaration, javafx.css.Declaration.isImportant, javafx.css.Declaration.getRule, javafx.css.Rule.getOrigin, javafx.css.StyleOrigin.compareTo и другие...
        // Доступ к полям: com.sun.javafx.css.CascadingStyle.style, com.sun.javafx.css.CascadingStyle.skinProp, com.sun.javafx.css.CascadingStyle.specificity, com.sun.javafx.css.CascadingStyle.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.CascadingStyle.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
