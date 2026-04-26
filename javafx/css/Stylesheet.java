package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/Stylesheet.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Stylesheet {

    // ========== ПОЛЯ ==========
    static final int BINARY_CSS_VERSION = 6;
    private final java.lang.String url;
    private javafx.css.StyleOrigin origin;
    private final javafx.collections.ObservableList rules;
    private final java.util.List fontFaces;
    private java.lang.String[] stringStore;

    // ========== МЕТОДЫ ==========

    public java.lang.String getUrl() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Stylesheet.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.StyleOrigin getOrigin() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Stylesheet.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOrigin(javafx.css.StyleOrigin arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.css.Stylesheet.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Stylesheet() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.css.Stylesheet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Stylesheet(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, javafx.css.Stylesheet$1.<init>, java.util.ArrayList.<init>
        // Доступ к полям: javafx.css.StyleOrigin.AUTHOR, javafx.css.Stylesheet.origin, javafx.css.Stylesheet.rules, javafx.css.Stylesheet.fontFaces, javafx.css.Stylesheet.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getRules() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Stylesheet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getFontFaces() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Stylesheet.fontFaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: javafx.css.Stylesheet.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: javafx.css.Stylesheet.url
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 56
        // Строковые константы: "/* ", " */", " */\n"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.collections.ObservableList.isEmpty, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get и другие...
        // Доступ к полям: javafx.css.Stylesheet.url, javafx.css.Stylesheet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 71
        // Вызовы методов: javafx.css.StyleOrigin.name, javafx.css.StyleConverter$StringStore.addString, java.io.DataOutputStream.writeShort, javafx.collections.ObservableList.size, javafx.collections.ObservableList.iterator и другие...
        // Доступ к полям: javafx.css.Stylesheet.origin, javafx.css.Stylesheet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 69
        // Вызовы методов: java.io.DataInputStream.readShort, javafx.css.StyleOrigin.valueOf, javafx.css.Stylesheet.setOrigin, java.util.ArrayList.<init>, javafx.css.Rule.readBinary и другие...
        // Доступ к полям: javafx.css.Stylesheet.stringStore, javafx.css.Stylesheet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final java.lang.String[] getStringStore() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Stylesheet.stringStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.css.Stylesheet loadBinary(java.net.URL arg0) throws java.io.IOException {
        // Байткод инструкций: 43
        // Вызовы методов: java.net.URL.openStream, java.net.URL.toExternalForm, javafx.css.Stylesheet.loadBinary, java.io.InputStream.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.css.Stylesheet loadBinary(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.css.Stylesheet.loadBinary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.css.Stylesheet loadBinary(java.io.InputStream arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 110
        // Строковые константы: "Wrong binary CSS version %s, e..."
        // Числовые константы: 40960, 2147483647
        // Вызовы методов: java.io.BufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readShort, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void convertToBinary(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 106
        // Строковые константы: "parameters may not be null", "source and destination may not...", "cannot read source file" и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.File.getAbsolutePath, java.lang.String.equals, java.io.File.canRead, java.io.File.exists и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void importStylesheet(javafx.css.Stylesheet arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: javafx.css.Stylesheet.getRules, java.util.List.isEmpty, java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator и другие...
        // Доступ к полям: javafx.css.Stylesheet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
