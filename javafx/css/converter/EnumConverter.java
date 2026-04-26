package javafx.css.converter;

// Декомпилировано с демаппингом из: javafx/css/converter/EnumConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class EnumConverter extends javafx.css.StyleConverter {

    // ========== ПОЛЯ ==========
    final java.lang.Class enumClass;
    private static java.util.Map converters;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public EnumConverter(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.css.StyleConverter.<init>
        // Доступ к полям: javafx.css.converter.EnumConverter.enumClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Enum convert(javafx.css.ParsedValue arg0, javafx.scene.text.Font arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.css.ParsedValue.getValue, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.String.replace, java.lang.String.toUpperCase
        // Доступ к полям: javafx.css.converter.EnumConverter.enumClass, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.css.StyleConverter.writeBinary, java.lang.Class.getName, javafx.css.StyleConverter$StringStore.addString, java.io.DataOutputStream.writeShort
        // Доступ к полям: javafx.css.converter.EnumConverter.enumClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.css.StyleConverter readBinary(java.io.DataInputStream arg0, java.lang.String[] arg1) throws java.io.IOException {
        // Байткод инструкций: 70
        // Вызовы методов: java.io.DataInputStream.readShort, java.lang.String.isEmpty, java.util.Map.containsKey, javafx.css.converter.EnumConverter.getInstance, com.sun.javafx.util.Logging.getCSSLogger и другие...
        // Доступ к полям: javafx.css.converter.EnumConverter.converters, com.sun.javafx.logging.PlatformLogger$Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.css.StyleConverter getInstance(java.lang.String arg0) {
        // Байткод инструкций: 312
        // Строковые константы: "com.sun.javafx.cursor.CursorTy...", "javafx.scene.layout.Background...", "com.sun.javafx.scene.layout.re..." и еще 16
        // Вызовы методов: java.lang.String.hashCode, java.lang.String.equals, javafx.css.converter.EnumConverter.<init>, java.lang.AssertionError.<init>, com.sun.javafx.util.Logging.getCSSLogger и другие...
        // Доступ к полям: javafx.css.converter.EnumConverter.$assertionsDisabled, com.sun.javafx.logging.PlatformLogger$Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: javafx.css.converter.EnumConverter.enumClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: javafx.css.converter.EnumConverter.enumClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.getName
        // Доступ к полям: javafx.css.converter.EnumConverter.enumClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convert(javafx.css.ParsedValue arg0, javafx.scene.text.Font arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.css.converter.EnumConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
