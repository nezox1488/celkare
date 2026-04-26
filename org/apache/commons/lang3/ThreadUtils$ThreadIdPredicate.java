package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/ThreadUtils$ThreadIdPredicate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThreadUtils$ThreadIdPredicate implements org.apache.commons.lang3.ThreadUtils$ThreadPredicate {

    // ========== ПОЛЯ ==========
    private final long threadId;

    // ========== МЕТОДЫ ==========

    public ThreadUtils$ThreadIdPredicate(long arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "The thread id must be greater ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils$ThreadIdPredicate.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean test(java.lang.Thread arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.getId
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils$ThreadIdPredicate.threadId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
