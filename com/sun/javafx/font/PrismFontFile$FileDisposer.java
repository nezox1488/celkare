package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismFontFile$FileDisposer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PrismFontFile$FileDisposer implements com.sun.javafx.font.DisposerRecord {

    // ========== ПОЛЯ ==========
    java.lang.String fileName;
    boolean isTracked;
    com.sun.javafx.font.PrismFontFile$FileRefCounter refCounter;
    com.sun.javafx.font.PrismFontFactory factory;
    java.lang.ref.WeakReference refKey;

    // ========== МЕТОДЫ ==========

    public PrismFontFile$FileDisposer(java.lang.String arg0, boolean arg1, com.sun.javafx.font.PrismFontFile$FileRefCounter arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.PrismFontFile$FileDisposer.fileName, com.sun.javafx.font.PrismFontFile$FileDisposer.isTracked, com.sun.javafx.font.PrismFontFile$FileDisposer.refCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFactory(com.sun.javafx.font.PrismFontFactory arg0, java.lang.ref.WeakReference arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.font.PrismFontFile$FileDisposer.factory, com.sun.javafx.font.PrismFontFile$FileDisposer.refKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 12
        // Вызовы методов: java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.font.PrismFontFile$FileDisposer.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$dispose$0() {
        // Байткод инструкций: 74
        // Вызовы методов: com.sun.javafx.font.PrismFontFile$FileRefCounter.decrement, java.io.File.<init>, java.io.File.length, java.io.File.delete, com.sun.javafx.font.FontFileWriter$FontTracker.getTracker и другие...
        // Доступ к полям: com.sun.javafx.font.PrismFontFile$FileDisposer.refCounter, com.sun.javafx.font.PrismFontFile$FileDisposer.fileName, com.sun.javafx.font.PrismFontFile$FileDisposer.isTracked, com.sun.javafx.font.PrismFontFile$FileDisposer.factory, com.sun.javafx.font.PrismFontFile$FileDisposer.refKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
