package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Ticker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Ticker {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Ticker SYSTEM_TICKER;

    // ========== МЕТОДЫ ==========

    protected Ticker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract long read();

    public static com.google.common.base.Ticker systemTicker() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.Ticker.SYSTEM_TICKER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
