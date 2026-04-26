package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/FontLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class FontLoader {

    // ========== МЕТОДЫ ==========

    public FontLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void loadFont(javafx.scene.text.Font arg0);

    public abstract java.util.List getFamilies();

    public abstract java.util.List getFontNames();

    public abstract java.util.List getFontNames(java.lang.String arg0);

    public abstract javafx.scene.text.Font font(java.lang.String arg0, javafx.scene.text.FontWeight arg1, javafx.scene.text.FontPosture arg2, float arg3);

    public abstract javafx.scene.text.Font[] loadFont(java.io.InputStream arg0, double arg1, boolean arg2);

    public abstract javafx.scene.text.Font[] loadFont(java.lang.String arg0, double arg1, boolean arg2);

    public abstract com.sun.javafx.tk.FontMetrics getFontMetrics(javafx.scene.text.Font arg0);

    public abstract float getCharWidth(char arg0, javafx.scene.text.Font arg1);

    public abstract float getSystemFontSize();

}
