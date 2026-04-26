package com.sun.javafx.stage;

// Декомпилировано с демаппингом из: com/sun/javafx/stage/EmbeddedWindowHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class EmbeddedWindowHelper extends com.sun.javafx.stage.WindowHelper {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.stage.EmbeddedWindowHelper theInstance;
    private static com.sun.javafx.stage.EmbeddedWindowHelper$EmbeddedWindowAccessor embeddedWindowAccessor;

    // ========== МЕТОДЫ ==========

    public EmbeddedWindowHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.stage.WindowHelper getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.stage.EmbeddedWindowHelper.theInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void initHelper(com.sun.javafx.stage.EmbeddedWindow arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.stage.EmbeddedWindowHelper.getInstance, com.sun.javafx.stage.EmbeddedWindowHelper.setHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void visibleChangingImpl(javafx.stage.Window arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.visibleChangingImpl, com.sun.javafx.stage.EmbeddedWindowHelper$EmbeddedWindowAccessor.doVisibleChanging
        // Доступ к полям: com.sun.javafx.stage.EmbeddedWindowHelper.embeddedWindowAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setEmbeddedWindowAccessor(com.sun.javafx.stage.EmbeddedWindowHelper$EmbeddedWindowAccessor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.stage.EmbeddedWindowHelper.embeddedWindowAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
