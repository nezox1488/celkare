package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinTextRangeProvider.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WinTextRangeProvider {

    // ========== ПОЛЯ ==========
    private static final int TextPatternRangeEndpoint_Start = 0;
    private static final int TextPatternRangeEndpoint_End = 1;
    private static final int TextUnit_Character = 0;
    private static final int TextUnit_Format = 1;
    private static final int TextUnit_Word = 2;
    private static final int TextUnit_Line = 3;
    private static final int TextUnit_Paragraph = 4;
    private static final int TextUnit_Page = 5;
    private static final int TextUnit_Document = 6;
    private static final int UIA_FontNameAttributeId = 40005;
    private static final int UIA_FontSizeAttributeId = 40006;
    private static final int UIA_FontWeightAttributeId = 40007;
    private static final int UIA_IsHiddenAttributeId = 40013;
    private static final int UIA_IsItalicAttributeId = 40014;
    private static final int UIA_IsReadOnlyAttributeId = 40015;
    private static int idCount;
    private int field4;
    private int start;
    private int end;
    private com.sun.glass.ui.win.WinAccessible accessible;
    private long peer;

    // ========== МЕТОДЫ ==========

    private static native void _initIDs();

    private native long _createTextRangeProvider(long arg0);

    private native void _destroyTextRangeProvider(long arg0);

    WinTextRangeProvider(com.sun.glass.ui.win.WinAccessible arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.win.WinAccessible.getNativeAccessible, com.sun.glass.ui.win.WinTextRangeProvider._createTextRangeProvider
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible, com.sun.glass.ui.win.WinTextRangeProvider.peer, com.sun.glass.ui.win.WinTextRangeProvider.idCount, com.sun.glass.ui.win.WinTextRangeProvider.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getNativeProvider() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider._destroyTextRangeProvider
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setRange(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getEnd() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end, com.sun.glass.ui.win.WinTextRangeProvider.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object getAttribute(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getAttribute
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isWordStart(java.text.BreakIterator arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.length, java.text.BreakIterator.isBoundary, java.lang.String.charAt, java.lang.Character.isLetterOrDigit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private long Clone() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.<init>, com.sun.glass.ui.win.WinTextRangeProvider.setRange, com.sun.glass.ui.win.WinTextRangeProvider.getNativeProvider
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private boolean Compare(com.sun.glass.ui.win.WinTextRangeProvider arg0) {
        // Байткод инструкций: 26
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int CompareEndpoints(int arg0, com.sun.glass.ui.win.WinTextRangeProvider arg1, int arg2) {
        // Байткод инструкций: 24
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ExpandToEnclosingUnit(int arg0) {
        // Байткод инструкций: 267
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.String.length, java.text.BreakIterator.getWordInstance, java.text.BreakIterator.setText, com.sun.glass.ui.win.WinTextRangeProvider.isWordStart и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end, javafx.scene.AccessibleAttribute.LINE_FOR_OFFSET, javafx.scene.AccessibleAttribute.LINE_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long FindAttribute(int arg0, com.sun.glass.ui.win.WinVariant arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "FindAttribute NOT IMPLEMENTED"
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long FindText(java.lang.String arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.String.substring, java.lang.String.toLowerCase, java.lang.String.lastIndexOf, java.lang.String.indexOf и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end, com.sun.glass.ui.win.WinTextRangeProvider.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private com.sun.glass.ui.win.WinVariant GetAttributeValue(int arg0) {
        // Байткод инструкций: 125
        // Строковые константы: "bold", "italic"
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, com.sun.glass.ui.win.WinVariant.<init>, javafx.scene.text.Font.getName, javafx.scene.text.Font.getSize, javafx.scene.text.Font.getStyle и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.FONT, com.sun.glass.ui.win.WinVariant.vt, com.sun.glass.ui.win.WinVariant.bstrVal, com.sun.glass.ui.win.WinVariant.dblVal, javafx.scene.text.FontWeight.BOLD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double[] GetBoundingRectangles() {
        // Байткод инструкций: 136
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.String.length, java.lang.String.charAt, java.lang.Integer.valueOf, javafx.geometry.Bounds.getMinX и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.end, com.sun.glass.ui.win.WinTextRangeProvider.start, javafx.scene.AccessibleAttribute.BOUNDS_FOR_RANGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long GetEnclosingElement() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinAccessible.getNativeAccessible
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.String GetText(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.Math.min, java.lang.String.substring
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.end, com.sun.glass.ui.win.WinTextRangeProvider.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int Move(int arg0, int arg1) {
        // Байткод инструкций: 369
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.String.length, java.lang.Math.min, java.lang.Math.max, java.text.BreakIterator.getWordInstance и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end, javafx.scene.AccessibleAttribute.LINE_FOR_OFFSET, javafx.scene.AccessibleAttribute.LINE_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int MoveEndpointByUnit(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 352
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.String.length, java.lang.Math.min, java.lang.Math.max, java.text.BreakIterator.getWordInstance и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end, javafx.scene.AccessibleAttribute.LINE_FOR_OFFSET, javafx.scene.AccessibleAttribute.LINE_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void MoveEndpointByRange(int arg0, com.sun.glass.ui.win.WinTextRangeProvider arg1, int arg2) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.glass.ui.win.WinTextRangeProvider.getAttribute, java.lang.String.length, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: javafx.scene.AccessibleAttribute.TEXT, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void Select() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible, javafx.scene.AccessibleAction.SET_TEXT_SELECTION, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void AddToSelection() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void RemoveFromSelection() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ScrollIntoView(boolean arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, com.sun.glass.ui.win.WinAccessible.executeAction
        // Доступ к полям: com.sun.glass.ui.win.WinTextRangeProvider.accessible, javafx.scene.AccessibleAction.SHOW_TEXT_RANGE, com.sun.glass.ui.win.WinTextRangeProvider.start, com.sun.glass.ui.win.WinTextRangeProvider.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long[] GetChildren() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
