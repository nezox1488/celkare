package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinDnDClipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinDnDClipboard extends com.sun.glass.ui.win.WinSystemClipboard {

    // ========== ПОЛЯ ==========
    private static int dragButton;
    private int sourceSupportedActions;

    // ========== МЕТОДЫ ==========

    public WinDnDClipboard(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinDnDClipboard.sourceSupportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void create() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void dispose();

    protected boolean isOwner() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.win.WinDnDClipboard.getDragButton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void pushTargetActionToSystem(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "[Target Action] not supported!..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void push(java.lang.Object[] arg0, int arg1);

    protected boolean pop() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.win.WinDnDClipboard.getPtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.sun.glass.ui.win.WinDnDClipboard getInstance() {
        // Байткод инструкций: 4
        // Строковые константы: "DND"
        // Вызовы методов: com.sun.glass.ui.win.WinDnDClipboard.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Windows DnD Clipboard"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDragButton() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinDnDClipboard.dragButton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setDragButton(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.glass.ui.win.WinDnDClipboard.dragButton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int supportedSourceActionsFromSystem() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.win.WinSystemClipboard.supportedSourceActionsFromSystem
        // Доступ к полям: com.sun.glass.ui.win.WinDnDClipboard.sourceSupportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void setSourceSupportedActions(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.win.WinDnDClipboard.sourceSupportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
