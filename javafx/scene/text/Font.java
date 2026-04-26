package javafx.scene.text;

// Декомпилировано с демаппингом из: javafx/scene/text/Font.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Font {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DEFAULT_FAMILY = "System";
    private static final java.lang.String DEFAULT_FULLNAME = "System Regular";
    private static float defaultSystemFontSize;
    private static javafx.scene.text.Font DEFAULT;
    private java.lang.String name;
    private java.lang.String family;
    private java.lang.String style;
    private double size;
    private int hash;
    private java.lang.Object nativeFont;

    // ========== МЕТОДЫ ==========

    private static float getDefaultSystemFontSize() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.getSystemFontSize
        // Доступ к полям: javafx.scene.text.Font.defaultSystemFontSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static synchronized javafx.scene.text.Font getDefault() {
        // Байткод инструкций: 12
        // Строковые константы: "System Regular"
        // Вызовы методов: javafx.scene.text.Font.getDefaultSystemFontSize, javafx.scene.text.Font.<init>
        // Доступ к полям: javafx.scene.text.Font.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getFamilies() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.getFamilies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getFontNames() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.getFontNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getFontNames(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.getFontNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font font(java.lang.String arg0, javafx.scene.text.FontWeight arg1, javafx.scene.text.FontPosture arg2, double arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "", "System"
        // Вызовы методов: java.lang.String.equals, javafx.scene.text.Font.getDefaultSystemFontSize, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font font(java.lang.String arg0, javafx.scene.text.FontWeight arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Font.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font font(java.lang.String arg0, javafx.scene.text.FontPosture arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Font.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font font(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Font.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font font(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.text.Font.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font font(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Font.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.text.Font.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getFamily() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.text.Font.family
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.text.Font.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.text.Font.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public Font(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Font.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Font(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "", "System Regular"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.equals, javafx.scene.text.Font.getDefaultSystemFontSize, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader
        // Доступ к полям: javafx.scene.text.Font.hash, javafx.scene.text.Font.name, javafx.scene.text.Font.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Font(java.lang.Object arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, double arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.text.Font.hash, javafx.scene.text.Font.nativeFont, javafx.scene.text.Font.family, javafx.scene.text.Font.name, javafx.scene.text.Font.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.text.Font loadFont(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Font.loadFontInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font[] loadFonts(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Font.loadFontInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.text.Font[] loadFontInternal(java.lang.String arg0, double arg1, boolean arg2) {
        // Байткод инструкций: 129
        // Строковые константы: "file", "read"
        // Вызовы методов: java.net.URL.<init>, javafx.scene.text.Font.getDefaultSystemFontSize, java.net.URL.getProtocol, java.lang.String.equals, java.net.URL.getFile и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font loadFont(java.io.InputStream arg0, double arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.text.Font.getDefaultSystemFontSize, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.loadFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.text.Font[] loadFonts(java.io.InputStream arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.text.Font.getDefaultSystemFontSize, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getFontLoader, com.sun.javafx.tk.FontLoader.loadFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "Font[name=", ", family=", ", style=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: javafx.scene.text.Font.name, javafx.scene.text.Font.family, javafx.scene.text.Font.style, javafx.scene.text.Font.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: javafx.scene.text.Font.name, javafx.scene.text.Font.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 34
        // Числовые константы: 17, 37, 37
        // Вызовы методов: java.lang.String.hashCode, java.lang.Double.doubleToLongBits
        // Доступ к полям: javafx.scene.text.Font.hash, javafx.scene.text.Font.name, javafx.scene.text.Font.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.Object getNativeFont() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.text.Font.nativeFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setNativeFont(java.lang.Object arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 13
        // Доступ к полям: javafx.scene.text.Font.nativeFont, javafx.scene.text.Font.name, javafx.scene.text.Font.family, javafx.scene.text.Font.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.scene.text.Font nativeFont(java.lang.Object arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, double arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.text.Font.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
