package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/ClipboardAssistance.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ClipboardAssistance {

    // ========== ПОЛЯ ==========
    private final java.util.HashMap cacheData;
    private final com.sun.glass.ui.Clipboard clipboard;
    private int supportedActions;

    // ========== МЕТОДЫ ==========

    public ClipboardAssistance(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 1342177279
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.get, com.sun.glass.ui.Clipboard.add
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.cacheData, com.sun.glass.ui.ClipboardAssistance.supportedActions, com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.remove
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.flush
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard, com.sun.glass.ui.ClipboardAssistance.cacheData, com.sun.glass.ui.ClipboardAssistance.supportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void emptyCache() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.clear
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.cacheData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCacheEmpty() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.isEmpty
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.cacheData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setData(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.put
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.cacheData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getData(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.getData
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSupportedActions(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.supportedActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSupportedSourceActions() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.getSupportedSourceActions
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setTargetAction(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.setTargetAction
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void contentChanged() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void actionPerformed(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getMimeTypes() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Clipboard.getMimeTypes
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.ClipboardAssistance.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
