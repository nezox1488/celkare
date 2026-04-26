package com.sun.javafx.text;

// Декомпилировано с демаппингом из: com/sun/javafx/text/PrismTextLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrismTextLayout implements com.sun.javafx.scene.text.TextLayout {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.geom.transform.BaseTransform IDENTITY;
    private static final int X_MIN_INDEX = 0;
    private static final int Y_MIN_INDEX = 1;
    private static final int X_MAX_INDEX = 2;
    private static final int Y_MAX_INDEX = 3;
    private static final java.util.Hashtable stringCache;
    private static final java.lang.Object CACHE_SIZE_LOCK;
    private static int cacheSize;
    private static final int MAX_STRING_SIZE = 256;
    private static final int MAX_CACHE_SIZE;
    private char[] text;
    private com.sun.javafx.scene.text.TextSpan[] spans;
    private com.sun.javafx.font.PGFont font;
    private com.sun.javafx.font.FontStrike strike;
    private java.lang.Integer cacheKey;
    private com.sun.javafx.text.TextLine[] lines;
    private com.sun.javafx.text.TextRun[] runs;
    private int runCount;
    private com.sun.javafx.geom.BaseBounds logicalBounds;
    private com.sun.javafx.geom.RectBounds visualBounds;
    private float layoutWidth;
    private float layoutHeight;
    private float wrapWidth;
    private float spacing;
    private com.sun.javafx.text.LayoutCache layoutCache;
    private com.sun.javafx.geom.Shape shape;
    private int flags;
    private int tabSize;

    // ========== МЕТОДЫ ==========

    public PrismTextLayout() {
        // Байткод инструкций: 14
        // Числовые константы: 262144
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.tabSize, com.sun.javafx.text.PrismTextLayout.logicalBounds, com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.relayout
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.layoutCache, com.sun.javafx.text.PrismTextLayout.runs, com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void relayout() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.makeEmpty
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.logicalBounds, com.sun.javafx.text.PrismTextLayout.visualBounds, com.sun.javafx.text.PrismTextLayout.layoutHeight, com.sun.javafx.text.PrismTextLayout.layoutWidth, com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean setContent(com.sun.javafx.scene.text.TextSpan[] arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.reset и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.spans, com.sun.javafx.text.PrismTextLayout.font, com.sun.javafx.text.PrismTextLayout.strike, com.sun.javafx.text.PrismTextLayout.text, com.sun.javafx.text.PrismTextLayout.cacheKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setContent(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.reset, com.sun.javafx.font.PGFont.getStrike, java.lang.String.toCharArray, java.lang.String.length, java.lang.String.hashCode
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.spans, com.sun.javafx.text.PrismTextLayout.font, com.sun.javafx.text.PrismTextLayout.IDENTITY, com.sun.javafx.text.PrismTextLayout.strike, com.sun.javafx.text.PrismTextLayout.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setDirection(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.reset
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setBoundsType(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.reset
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setAlignment(int arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 262144, 262144, 524288, 1048576, 2097152 и еще 4
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.reset, com.sun.javafx.text.PrismTextLayout.relayout и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setWrapWidth(float arg0) {
        // Байткод инструкций: 66
        // Числовые константы: 262144
        // Вызовы методов: java.lang.Float.isInfinite, java.lang.Float.isNaN, java.lang.Math.max, com.sun.javafx.text.PrismTextLayout.relayout и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.wrapWidth, com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.text.PrismTextLayout.flags, com.sun.javafx.text.PrismTextLayout.layoutWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setLineSpacing(float arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.relayout
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void ensureLayout() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.layout
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.scene.text.TextLine[] getLines() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.scene.text.GlyphList[] getRuns() {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.text.TextLine.getRuns, java.lang.System.arraycopy
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.runCount, com.sun.javafx.text.PrismTextLayout.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.logicalBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.scene.text.TextSpan arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 206
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.text.TextLine.getRuns, com.sun.javafx.text.TextRun.getTextSpan, com.sun.javafx.text.TextRun.getLocation, com.sun.javafx.text.TextRun.isLeftBearing и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.text.PrismTextLayout.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.shape.PathElement[] getCaretShape(int arg0, boolean arg1, float arg2, float arg3) {
        // Байткод инструкций: 394
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.text.PrismTextLayout.getLineCount, com.sun.javafx.text.TextLine.getStart, com.sun.javafx.text.TextLine.getLength, com.sun.javafx.text.TextLine.getRuns и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.scene.text.TextLayout$Hit getHitInfo(float arg0, float arg1) {
        // Байткод инструкций: 126
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.text.PrismTextLayout.getLineIndex, com.sun.javafx.text.PrismTextLayout.getLineCount, com.sun.javafx.text.PrismTextLayout.getCharCount, com.sun.javafx.text.PrismTextLayout.isMirrored и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.shape.PathElement[] getRange(int arg0, int arg1, int arg2, float arg3, float arg4) {
        // Байткод инструкций: 480
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.text.PrismTextLayout.getLineCount, java.util.ArrayList.<init>, com.sun.javafx.text.TextLine.getBounds, com.sun.javafx.text.TextLine.getStart и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.text.PrismTextLayout.spacing, com.sun.javafx.text.PrismTextLayout.spans, com.sun.javafx.text.PrismTextLayout.IDENTITY, com.sun.javafx.text.PrismTextLayout.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Shape getShape(int arg0, com.sun.javafx.scene.text.TextSpan arg1) {
        // Байткод инструкций: 271
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.geom.transform.Translate2D.<init>, com.sun.javafx.text.TextLine.getBounds, com.sun.javafx.geom.RectBounds.getMinY и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.shape, com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.text.PrismTextLayout.spans, com.sun.javafx.text.PrismTextLayout.IDENTITY, com.sun.javafx.text.PrismTextLayout.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean setTabSize(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.relayout
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.tabSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int getLineIndex(float arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.getLineCount, com.sun.javafx.text.TextLine.getBounds, com.sun.javafx.geom.RectBounds.getHeight, com.sun.javafx.text.TextLine.getLeading
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.text.PrismTextLayout.spacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean copyCache() {
        // Байткод инструкций: 30
        // Числовые константы: 3932160, 262144
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.isMirrored
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags, com.sun.javafx.text.PrismTextLayout.wrapWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void initCache() {
        // Байткод инструкций: 135
        // Вызовы методов: java.util.Hashtable.get, java.lang.Object.equals, java.util.Arrays.equals, com.sun.javafx.text.PrismTextLayout.copyCache, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.cacheKey, com.sun.javafx.text.PrismTextLayout.layoutCache, com.sun.javafx.text.PrismTextLayout.stringCache, com.sun.javafx.text.LayoutCache.font, com.sun.javafx.text.PrismTextLayout.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getLineCount() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getCharCount() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.text.TextLine.getLength
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.text, com.sun.javafx.text.PrismTextLayout.lines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.scene.text.TextSpan[] getTextSpans() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.spans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.PGFont getFont() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDirection() {
        // Байткод инструкций: 34
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addTextRun(com.sun.javafx.text.TextRun arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.runCount, com.sun.javafx.text.PrismTextLayout.runs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void buildRuns(char[] arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.sun.javafx.text.GlyphLayout.getInstance, com.sun.javafx.text.GlyphLayout.breakRuns, com.sun.javafx.text.GlyphLayout.dispose
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.runCount, com.sun.javafx.text.PrismTextLayout.runs, com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shape(com.sun.javafx.text.TextRun arg0, char[] arg1, com.sun.javafx.text.GlyphLayout arg2) {
        // Байткод инструкций: 308
        // Строковые константы: "Segoe UI"
        // Числовые константы: 0.8, 0.75, 0.75, 0.75, 0.75
        // Вызовы методов: com.sun.javafx.text.TextRun.getTextSpan, com.sun.javafx.scene.text.TextSpan.getFont, com.sun.javafx.scene.text.TextSpan.getBounds, com.sun.javafx.scene.text.TextSpan.getText, java.lang.String.length и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.spans, com.sun.javafx.text.PrismTextLayout.IDENTITY, com.sun.javafx.text.PrismTextLayout.font, com.sun.javafx.text.PrismTextLayout.strike, com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.text.TextLine createLine(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 90
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.text.TextRun.getWidth, com.sun.javafx.text.TextRun.getAscent, java.lang.Math.min, com.sun.javafx.text.TextRun.getDescent и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.runCount, com.sun.javafx.text.PrismTextLayout.runs, com.sun.javafx.text.PrismTextLayout.layoutWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void reorderLine(com.sun.javafx.text.TextLine arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.javafx.text.TextLine.getRuns, com.sun.javafx.text.TextRun.isLinebreak, com.sun.javafx.text.TextRun.getLevel, java.text.Bidi.reorderVisually
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private char[] getText() {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.scene.text.TextSpan.getText, java.lang.String.length, java.lang.String.getChars и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.text, com.sun.javafx.text.PrismTextLayout.spans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isSimpleLayout() {
        // Байткод инструкций: 34
        // Числовые константы: 3932160, 2097152
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags, com.sun.javafx.text.PrismTextLayout.wrapWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isMirrored() {
        // Байткод инструкций: 30
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private float getMirroringWidth() {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.wrapWidth, com.sun.javafx.text.PrismTextLayout.layoutWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void reuseRuns() {
        // Байткод инструкций: 80
        // Вызовы методов: com.sun.javafx.text.TextRun.unwrap, com.sun.javafx.text.TextRun.isSplit, com.sun.javafx.text.TextRun.merge, com.sun.javafx.text.TextRun.isSplitLast и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.runCount, com.sun.javafx.text.PrismTextLayout.runs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float getTabAdvance() {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.scene.text.TextSpan.getFont, com.sun.javafx.font.PGFont.getStrike, com.sun.javafx.font.FontStrike.getCharAdvance и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.spans, com.sun.javafx.text.PrismTextLayout.IDENTITY, com.sun.javafx.text.PrismTextLayout.strike, com.sun.javafx.text.PrismTextLayout.tabSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void layout() {
        // Байткод инструкций: 879
        // Числовые константы: 3932160, 1048576, 1048576, 524288, 0.5 и еще 1
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.initCache, com.sun.javafx.text.PrismTextLayout.getText, com.sun.javafx.text.PrismTextLayout.isSimpleLayout, com.sun.javafx.text.PrismTextLayout.reuseRuns, com.sun.javafx.text.PrismTextLayout.buildRuns и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.text.PrismTextLayout.flags, com.sun.javafx.text.PrismTextLayout.wrapWidth, com.sun.javafx.text.PrismTextLayout.layoutCache, com.sun.javafx.text.LayoutCache.glyphs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getVisualBounds(int arg0) {
        // Байткод инструкций: 374
        // Числовые константы: Infinity, Infinity, -Infinity, -Infinity, 65535
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.ensureLayout, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.font.FontStrike.getFontResource, com.sun.javafx.font.FontStrike.getMetrics, com.sun.javafx.font.FontStrike.getSize и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.strike, com.sun.javafx.text.PrismTextLayout.flags, com.sun.javafx.text.PrismTextLayout.visualBounds, com.sun.javafx.text.PrismTextLayout.lines, com.sun.javafx.geom.Point2D.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void computeSideBearings(com.sun.javafx.text.TextLine arg0) {
        // Байткод инструкций: 226
        // Числовые константы: 65535, 65535
        // Вызовы методов: com.sun.javafx.text.TextLine.getRuns, com.sun.javafx.font.FontStrike.getFontResource, com.sun.javafx.font.FontStrike.getSize, com.sun.javafx.text.TextRun.getGlyphCount, com.sun.javafx.text.TextRun.getAdvance и другие...
        // Доступ к полям: com.sun.javafx.text.PrismTextLayout.strike
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
