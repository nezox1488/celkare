package com.viaversion.viaversion.exception;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/exception/InformativeException.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class InformativeException extends java.lang.Exception {

    // ========== ПОЛЯ ==========
    private final java.util.Map info;
    private int sources;

    // ========== МЕТОДЫ ==========

    public InformativeException(java.lang.Throwable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Exception.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.exception.InformativeException.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.exception.InformativeException set(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.exception.InformativeException.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.exception.InformativeException addSource(java.lang.Class arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Source "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.exception.InformativeException.getSource, com.viaversion.viaversion.exception.InformativeException.set
        // Доступ к полям: com.viaversion.viaversion.exception.InformativeException.sources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getSource(java.lang.Class arg0) {
        // Байткод инструкций: 18
        // Строковые константы: " (Anonymous)"
        // Вызовы методов: java.lang.Class.isAnonymousClass, java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMessage() {
        // Байткод инструкций: 45
        // Строковые константы: "Please report this on the Via ...", ", ", ": "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.exception.InformativeException.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Throwable fillInStackTrace() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
