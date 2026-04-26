package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseGraphicsResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseGraphicsResource implements com.sun.prism.GraphicsResource {

    // ========== ПОЛЯ ==========
    private final java.lang.Object disposerReferent;
    protected final com.sun.prism.impl.Disposer$Record disposerRecord;

    // ========== МЕТОДЫ ==========

    public BaseGraphicsResource(com.sun.prism.impl.BaseGraphicsResource arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.impl.BaseGraphicsResource.disposerReferent, com.sun.prism.impl.BaseGraphicsResource.disposerRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseGraphicsResource(com.sun.prism.impl.Disposer$Record arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.Disposer.addRecord
        // Доступ к полям: com.sun.prism.impl.BaseGraphicsResource.disposerReferent, com.sun.prism.impl.BaseGraphicsResource.disposerRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void dispose();

}
