package javafx.css.converter;

// Декомпилировано с демаппингом из: javafx/css/converter/URLConverter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class URLConverter extends javafx.css.StyleConverter {

    // ========== МЕТОДЫ ==========

    public static javafx.css.StyleConverter getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.css.converter.URLConverter$Holder.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private URLConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.css.StyleConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convert(javafx.css.ParsedValue arg0, javafx.scene.text.Font arg1) {
        // Байткод инструкций: 95
        // Строковые константы: "url("
        // Вызовы методов: javafx.css.ParsedValue.getValue, javafx.css.converter.StringConverter.getInstance, javafx.css.StyleConverter.convert, java.lang.String.trim, java.lang.String.isEmpty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.URL resolve(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 108
        // Строковые константы: "/"
        // Вызовы методов: java.net.URI.<init>, java.net.URI.isAbsolute, java.net.URI.toURL, javafx.css.converter.URLConverter.resolveRuntimeImport, java.net.URI.getPath и другие...
        // Доступ к полям: com.sun.javafx.logging.PlatformLogger$Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.net.URL resolveRuntimeImport(java.net.URI arg0) {
        // Байткод инструкций: 116
        // Строковые константы: "/", "com/sun/javafx/scene/control/s...", "com/sun/javafx/scene/control/s..." и еще 7
        // Вызовы методов: java.net.URI.getPath, java.lang.String.startsWith, java.lang.String.substring, java.lang.String.endsWith, java.io.PrintStream.println и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "URLType"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convert(javafx.css.ParsedValue arg0, javafx.scene.text.Font arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.css.converter.URLConverter.convert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.URL lambda$resolveRuntimeImport$0() throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Class.getProtectionDomain, java.security.ProtectionDomain.getCodeSource, java.security.CodeSource.getLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
