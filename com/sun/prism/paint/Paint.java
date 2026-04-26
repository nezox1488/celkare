package com.sun.prism.paint;

// Декомпилировано с демаппингом из: com/sun/prism/paint/Paint.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Paint {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.paint.Paint$Type type;
    private final boolean proportional;
    private final boolean isMutable;

    // ========== МЕТОДЫ ==========

    Paint(com.sun.prism.paint.Paint$Type arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.paint.Paint.type, com.sun.prism.paint.Paint.proportional, com.sun.prism.paint.Paint.isMutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.prism.paint.Paint$Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Paint.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isProportional() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Paint.proportional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isOpaque();

    public boolean isMutable() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.paint.Paint.isMutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
