package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/GlyphLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class GlyphLayout {

    // ========== ПОЛЯ ==========
    public static final int CANONICAL_SUBSTITUTION = 1073741824;
    public static final int LAYOUT_LEFT_TO_RIGHT = 1;
    public static final int LAYOUT_RIGHT_TO_LEFT = 2;
    public static final int LAYOUT_NO_START_CONTEXT = 4;
    public static final int LAYOUT_NO_LIMIT_CONTEXT = 8;
    public static final int HINTING = 16;
    private static java.lang.reflect.Method isIdeographicMethod;
    private static com.sun.javafx.text.GlyphLayout reusableGL;
    private static boolean inUse;

    // ========== МЕТОДЫ ==========

    public GlyphLayout() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.text.TextRun addTextRun(com.sun.javafx.text.PrismTextLayout arg0, char[] arg1, int arg2, int arg3, com.sun.javafx.font.PGFont arg4, com.sun.javafx.scene.text.TextSpan arg5, byte arg6) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.text.TextRun.<init>, com.sun.javafx.text.PrismTextLayout.addTextRun
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.text.TextRun addTextRun(com.sun.javafx.text.PrismTextLayout arg0, char[] arg1, int arg2, int arg3, com.sun.javafx.font.PGFont arg4, com.sun.javafx.scene.text.TextSpan arg5, byte arg6, boolean arg7) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.text.GlyphLayout.addTextRun, com.sun.javafx.text.TextRun.<init>, com.sun.javafx.text.PrismTextLayout.addTextRun
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int breakRuns(com.sun.javafx.text.PrismTextLayout arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 526
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.getTextSpans, com.sun.javafx.scene.text.TextSpan.getText, java.lang.String.length, com.sun.javafx.scene.text.TextSpan.getFont, com.sun.javafx.text.PrismTextLayout.getFont и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract void layout(com.sun.javafx.text.TextRun arg0, com.sun.javafx.font.PGFont arg1, com.sun.javafx.font.FontStrike arg2, char[] arg3);

    protected int getInitialSlot(com.sun.javafx.font.FontResource arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.isJreFont, com.sun.javafx.font.FontResource.getFullName, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.PrismFontFactory.debugFonts, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.sun.javafx.text.GlyphLayout newInstance() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getFontFactory, com.sun.javafx.font.PrismFontFactory.createGlyphLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.text.GlyphLayout getInstance() {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.text.GlyphLayout.newInstance
        // Доступ к полям: com.sun.javafx.text.GlyphLayout.inUse, com.sun.javafx.text.GlyphLayout.reusableGL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.GlyphLayout.reusableGL, com.sun.javafx.text.GlyphLayout.inUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isIdeographic(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.reflect.Method.invoke, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.javafx.text.GlyphLayout.isIdeographicMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
