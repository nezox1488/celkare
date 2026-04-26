package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/TextLine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TextLine implements com.sun.javafx.scene.text.TextLine {

    // ========== ПОЛЯ ==========
    com.sun.javafx.text.TextRun[] runs;
    com.sun.javafx.geom.RectBounds bounds;
    float lsb;
    float rsb;
    float leading;
    int start;
    int length;

    // ========== МЕТОДЫ ==========

    public TextLine(int arg0, int arg1, com.sun.javafx.text.TextRun[] arg2, float arg3, float arg4, float arg5, float arg6) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.text.TextLine.start, com.sun.javafx.text.TextLine.length, com.sun.javafx.text.TextLine.bounds, com.sun.javafx.text.TextLine.leading, com.sun.javafx.text.TextLine.runs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getLeading() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.leading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.text.TextRun[] getRuns() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.runs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSideBearings(float arg0, float arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.TextLine.lsb, com.sun.javafx.text.TextLine.rsb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLeftSideBearing() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.lsb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getRightSideBearing() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextLine.rsb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAlignment(float arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.RectBounds.setMinX, com.sun.javafx.geom.RectBounds.getMaxX, com.sun.javafx.geom.RectBounds.setMaxX
        // Доступ к полям: com.sun.javafx.text.TextLine.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWidth(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.setMaxX
        // Доступ к полям: com.sun.javafx.text.TextLine.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.scene.text.GlyphList[] getRuns() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.text.TextLine.getRuns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
