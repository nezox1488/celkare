package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/ThreadUtils$NamePredicate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThreadUtils$NamePredicate implements org.apache.commons.lang3.ThreadUtils$ThreadPredicate, org.apache.commons.lang3.ThreadUtils$ThreadGroupPredicate {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;

    // ========== МЕТОДЫ ==========

    public ThreadUtils$NamePredicate(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "The name must not be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils$NamePredicate.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean test(java.lang.ThreadGroup arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.ThreadGroup.getName, java.lang.String.equals
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils$NamePredicate.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean test(java.lang.Thread arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.getName, java.lang.String.equals
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils$NamePredicate.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
