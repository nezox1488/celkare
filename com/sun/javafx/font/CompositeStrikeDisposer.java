package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/CompositeStrikeDisposer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class CompositeStrikeDisposer implements com.sun.javafx.font.DisposerRecord {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.FontResource fontResource;
    com.sun.javafx.font.FontStrikeDesc desc;
    boolean disposed;

    // ========== МЕТОДЫ ==========

    public CompositeStrikeDisposer(com.sun.javafx.font.FontResource arg0, com.sun.javafx.font.FontStrikeDesc arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.CompositeStrikeDisposer.disposed, com.sun.javafx.font.CompositeStrikeDisposer.fontResource, com.sun.javafx.font.CompositeStrikeDisposer.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.font.FontResource.getStrikeMap, java.util.Map.get, java.lang.ref.WeakReference.get, java.util.Map.remove
        // Доступ к полям: com.sun.javafx.font.CompositeStrikeDisposer.disposed, com.sun.javafx.font.CompositeStrikeDisposer.fontResource, com.sun.javafx.font.CompositeStrikeDisposer.desc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
