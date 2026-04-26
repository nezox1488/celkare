package com.sun.javafx.font.coretext;

// Декомпилировано с демаппингом из: com/sun/javafx/font/coretext/CTStrikeDisposer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CTStrikeDisposer implements com.sun.javafx.font.DisposerRecord {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.FontResource fontResource;
    private com.sun.javafx.font.FontStrikeDesc desc;
    private long fontRef;
    private boolean disposed;

    // ========== МЕТОДЫ ==========

    public CTStrikeDisposer(com.sun.javafx.font.FontResource arg0, com.sun.javafx.font.FontStrikeDesc arg1, long arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.coretext.CTStrikeDisposer.fontRef, com.sun.javafx.font.coretext.CTStrikeDisposer.disposed, com.sun.javafx.font.coretext.CTStrikeDisposer.fontResource, com.sun.javafx.font.coretext.CTStrikeDisposer.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.font.FontResource.getStrikeMap, java.util.Map.get, java.lang.ref.WeakReference.get, java.util.Map.remove, com.sun.javafx.font.coretext.OS.CFRelease
        // Доступ к полям: com.sun.javafx.font.coretext.CTStrikeDisposer.disposed, com.sun.javafx.font.coretext.CTStrikeDisposer.fontResource, com.sun.javafx.font.coretext.CTStrikeDisposer.desc, com.sun.javafx.font.coretext.CTStrikeDisposer.fontRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
