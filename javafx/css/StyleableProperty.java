package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/StyleableProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface StyleableProperty implements javafx.beans.value.WritableValue {

    // ========== МЕТОДЫ ==========

    public abstract void applyStyle(javafx.css.StyleOrigin arg0, java.lang.Object arg1);

    public abstract javafx.css.StyleOrigin getStyleOrigin();

    public abstract javafx.css.CssMetaData getCssMetaData();

}
