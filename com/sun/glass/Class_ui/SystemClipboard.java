package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/SystemClipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class SystemClipboard extends com.sun.glass.ui.Clipboard {

    // ========== МЕТОДЫ ==========

    protected SystemClipboard(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Clipboard.<init>, com.sun.glass.ui.Application.checkEventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean isOwner();

    protected abstract void pushToSystem(java.util.HashMap arg0, int arg1);

    protected abstract void pushTargetActionToSystem(int arg0);

    protected abstract java.lang.Object popFromSystem(java.lang.String arg0);

    protected abstract int supportedSourceActionsFromSystem();

    protected abstract java.lang.String[] mimesFromSystem();

    public void flush(com.sun.glass.ui.ClipboardAssistance arg0, java.util.HashMap arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.SystemClipboard.setSharedData, com.sun.glass.ui.SystemClipboard.pushToSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSupportedSourceActions() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.SystemClipboard.isOwner, com.sun.glass.ui.Clipboard.getSupportedSourceActions, com.sun.glass.ui.SystemClipboard.supportedSourceActionsFromSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setTargetAction(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.SystemClipboard.pushTargetActionToSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getLocalData(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Clipboard.getData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getData(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.SystemClipboard.isOwner, com.sun.glass.ui.SystemClipboard.getLocalData, com.sun.glass.ui.SystemClipboard.popFromSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getMimeTypes() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.SystemClipboard.isOwner, com.sun.glass.ui.Clipboard.getMimeTypes, com.sun.glass.ui.SystemClipboard.mimesFromSystem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Строковые константы: "System Clipboard"
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
