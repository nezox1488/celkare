package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/TextRun.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TextRun implements com.sun.javafx.scene.text.GlyphList {

    // ========== ПОЛЯ ==========
    int glyphCount;
    int[] gids;
    float[] positions;
    int[] charIndices;
    int start;
    int length;
    float width;
    byte level;
    int script;
    com.sun.javafx.scene.text.TextSpan span;
    com.sun.javafx.text.TextLine line;
    com.sun.javafx.geom.Point2D location;
    private float ascent;
    private float descent;
    private float leading;
    int flags;
    int slot;
    static final int FLAGS_TAB = 1;
    static final int FLAGS_LINEBREAK = 2;
    static final int FLAGS_SOFTBREAK = 4;
    static final int FLAGS_NO_LINK_BEFORE = 8;
    static final int FLAGS_NO_LINK_AFTER = 16;
    static final int FLAGS_COMPLEX = 32;
    static final int FLAGS_EMBEDDED = 64;
    static final int FLAGS_SPLIT = 128;
    static final int FLAGS_SPLIT_LAST = 256;
    static final int FLAGS_LEFT_BEARING = 512;
    static final int FLAGS_RIGHT_BEARING = 1024;
    static final int FLAGS_CANONICAL = 2048;
    static final int FLAGS_COMPACT = 4096;
    float cacheWidth;
    int cacheIndex;

    // ========== МЕТОДЫ ==========

    public TextRun(int arg0, int arg1, byte arg2, boolean arg3, int arg4, com.sun.javafx.scene.text.TextSpan arg5, int arg6, boolean arg7) {
        // Байткод инструкций: 54
        // Числовые константы: -1.0
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.width, com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.slot, com.sun.javafx.text.TextRun.cacheWidth, com.sun.javafx.text.TextRun.cacheIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEnd() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.text.TextRun.start, com.sun.javafx.text.TextRun.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.RectBounds getLineBounds() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.text.TextLine.getBounds
        // Доступ к полям: com.sun.javafx.text.TextRun.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLine(com.sun.javafx.text.TextLine arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.text.TextRun.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getScript() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.script
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.scene.text.TextSpan getTextSpan() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.span
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getSlot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.slot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isLinebreak() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCanonical() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSoftbreak() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBreak() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTab() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmbedded() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNoLinkBefore() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNoLinkAfter() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSplit() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSplitLast() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isComplex() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLeftBearing() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRightBearing() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLeftToRight() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.text.TextRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setComplex(boolean arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getWidth() {
        // Байткод инструкций: 57
        // Числовые константы: -1.0
        // Доступ к полям: com.sun.javafx.text.TextRun.width, com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getHeight() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.text.TextRun.ascent, com.sun.javafx.text.TextRun.descent, com.sun.javafx.text.TextRun.leading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setWidth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.text.TextRun.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMetrics(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.text.TextRun.ascent, com.sun.javafx.text.TextRun.descent, com.sun.javafx.text.TextRun.leading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAscent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.ascent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getDescent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.descent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getLeading() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.leading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLocation(float arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>
        // Доступ к полям: com.sun.javafx.text.TextRun.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D getLocation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.location
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTab() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEmbedded(com.sun.javafx.geom.RectBounds arg0, int arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.geom.RectBounds.getWidth, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getHeight
        // Доступ к полям: com.sun.javafx.text.TextRun.width, com.sun.javafx.text.TextRun.ascent, com.sun.javafx.text.TextRun.descent, com.sun.javafx.text.TextRun.length, com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLinebreak() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSoftbreak() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLeftBearing() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRightBearing() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWrapIndex(float arg0) {
        // Байткод инструкций: 123
        // Вызовы методов: com.sun.javafx.text.TextRun.isLeftToRight, com.sun.javafx.text.TextRun.getCharOffset и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getGlyphCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getGlyphCode(int arg0) {
        // Байткод инструкций: 29
        // Числовые константы: 65535
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.gids, com.sun.javafx.text.TextRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getPosX(int arg0) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.javafx.text.TextRun.getWidth и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.cacheIndex, com.sun.javafx.text.TextRun.cacheWidth, com.sun.javafx.text.TextRun.positions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPosY(int arg0) {
        // Байткод инструкций: 27
        // Доступ к полям: com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.positions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getAdvance(int arg0) {
        // Байткод инструкций: 30
        // Доступ к полям: com.sun.javafx.text.TextRun.flags, com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void shape(int arg0, int[] arg1, float[] arg2, int[] arg3) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.gids, com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.charIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shape(int arg0, int[] arg1, float[] arg2) {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.gids, com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.charIndices, com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getXAtOffset(int arg0, boolean arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: com.sun.javafx.text.TextRun.isLeftToRight, com.sun.javafx.text.TextRun.getWidth, com.sun.javafx.text.TextRun.getGlyphIndex, com.sun.javafx.text.TextRun.getPosX, com.sun.javafx.text.TextRun.isTab и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.length, com.sun.javafx.text.TextRun.glyphCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getGlyphAtX(float arg0, int[] arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: com.sun.javafx.text.TextRun.isLeftToRight, com.sun.javafx.text.TextRun.getAdvance, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOffsetAtX(float arg0, int[] arg1) {
        // Байткод инструкций: 37
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.javafx.text.TextRun.getGlyphAtX, com.sun.javafx.text.TextRun.getCharOffset
        // Доступ к полям: com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.width, com.sun.javafx.text.TextRun.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void reset() {
        // Байткод инструкций: 25
        // Числовые константы: -1.0
        // Доступ к полям: com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.charIndices, com.sun.javafx.text.TextRun.gids, com.sun.javafx.text.TextRun.width, com.sun.javafx.text.TextRun.leading
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.text.TextRun split(int arg0) {
        // Байткод инструкций: 178
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: com.sun.javafx.text.TextRun.isComplex, com.sun.javafx.text.TextRun.isCanonical, com.sun.javafx.text.TextRun.<init>, com.sun.javafx.text.TextRun.setMetrics, com.sun.javafx.text.TextRun.shape и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.length, com.sun.javafx.text.TextRun.start, com.sun.javafx.text.TextRun.level, com.sun.javafx.text.TextRun.script, com.sun.javafx.text.TextRun.span
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void merge(com.sun.javafx.text.TextRun arg0) {
        // Байткод инструкций: 52
        // Числовые константы: -1.0, -1.0, -1.0
        // Доступ к полям: com.sun.javafx.text.TextRun.length, com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.width, com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.text.TextRun unwrap() {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.text.TextRun.isComplex, com.sun.javafx.text.TextRun.isCanonical, com.sun.javafx.text.TextRun.<init>, com.sun.javafx.text.TextRun.shape, com.sun.javafx.text.TextRun.setWidth и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.start, com.sun.javafx.text.TextRun.length, com.sun.javafx.text.TextRun.level, com.sun.javafx.text.TextRun.script, com.sun.javafx.text.TextRun.span
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void justify(int arg0, float arg1) {
        // Байткод инструкций: 41
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.javafx.text.TextRun.getGlyphIndex, com.sun.javafx.text.TextRun.setComplex
        // Доступ к полям: com.sun.javafx.text.TextRun.positions, com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGlyphIndex(int arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.sun.javafx.text.TextRun.isLeftToRight, com.sun.javafx.text.TextRun.getGlyphIndex и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.charIndices, com.sun.javafx.text.TextRun.glyphCount, com.sun.javafx.text.TextRun.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCharOffset(int arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.text.TextRun.charIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 105
        // Строковые константы: "TextRun start=", ", length=", ", script=" и еще 7
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, com.sun.javafx.text.TextRun.isLinebreak, com.sun.javafx.text.TextRun.isSoftbreak, com.sun.javafx.text.TextRun.isComplex и другие...
        // Доступ к полям: com.sun.javafx.text.TextRun.start, com.sun.javafx.text.TextRun.length, com.sun.javafx.text.TextRun.script, com.sun.javafx.text.TextRun.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
