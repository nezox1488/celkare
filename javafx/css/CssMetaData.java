package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/CssMetaData.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class CssMetaData {

    // ========== ПОЛЯ ==========
    private final java.lang.String property;
    private final javafx.css.StyleConverter converter;
    private final java.lang.Object initialValue;
    private final java.util.List subProperties;
    private final boolean inherits;

    // ========== МЕТОДЫ ==========

    public void set(javafx.css.Styleable arg0, java.lang.Object arg1, javafx.css.StyleOrigin arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.css.CssMetaData.getStyleableProperty, javafx.css.StyleableProperty.getStyleOrigin, javafx.css.StyleableProperty.getValue, java.lang.Object.equals, javafx.css.StyleableProperty.applyStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean isSettable(javafx.css.Styleable arg0);

    public abstract javafx.css.StyleableProperty getStyleableProperty(javafx.css.Styleable arg0);

    public final java.lang.String getProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.CssMetaData.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.css.StyleConverter getConverter() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.CssMetaData.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getInitialValue(javafx.css.Styleable arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.CssMetaData.initialValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List getSubProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.CssMetaData.subProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isInherits() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.CssMetaData.inherits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected CssMetaData(java.lang.String arg0, javafx.css.StyleConverter arg1, java.lang.Object arg2, boolean arg3, java.util.List arg4) {
        // Байткод инструкций: 38
        // Строковые константы: "neither property nor converter..."
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.unmodifiableList, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: javafx.css.CssMetaData.property, javafx.css.CssMetaData.converter, javafx.css.CssMetaData.initialValue, javafx.css.CssMetaData.inherits, javafx.css.CssMetaData.subProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected CssMetaData(java.lang.String arg0, javafx.css.StyleConverter arg1, java.lang.Object arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.css.CssMetaData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected CssMetaData(java.lang.String arg0, javafx.css.StyleConverter arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.css.CssMetaData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected CssMetaData(java.lang.String arg0, javafx.css.StyleConverter arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.css.CssMetaData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: javafx.css.CssMetaData.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: javafx.css.CssMetaData.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 43
        // Строковые константы: "CSSProperty {", "property: ", ", converter: " и еще 5
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.String.valueOf, java.lang.StringBuilder.toString
        // Доступ к полям: javafx.css.CssMetaData.property, javafx.css.CssMetaData.converter, javafx.css.CssMetaData.initialValue, javafx.css.CssMetaData.inherits, javafx.css.CssMetaData.subProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
