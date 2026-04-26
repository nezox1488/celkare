package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/ExtendedThreadInformation.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ExtendedThreadInformation implements org.apache.logging.log4j.message.ThreadInformation {

    // ========== ПОЛЯ ==========
    private final java.lang.management.ThreadInfo threadInfo;

    // ========== МЕТОДЫ ==========

    ExtendedThreadInformation(java.lang.management.ThreadInfo arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.ExtendedThreadInformation.threadInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printThreadInfo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 44
        // Строковые константы: " Id=", " (suspended)", " (in native)"
        // Вызовы методов: java.lang.management.ThreadInfo.getThreadName, org.apache.logging.log4j.util.StringBuilders.appendDqValue, java.lang.StringBuilder.append, java.lang.management.ThreadInfo.getThreadId, org.apache.logging.log4j.message.ExtendedThreadInformation.formatState
        // Доступ к полям: org.apache.logging.log4j.message.ExtendedThreadInformation.threadInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void printStack(java.lang.StringBuilder arg0, java.lang.StackTraceElement[] arg1) {
        // Байткод инструкций: 180
        // Строковые константы: "	at ", "	-  blocked on ", "	-  waiting on " и еще 4
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.StackTraceElement.toString, java.lang.management.ThreadInfo.getLockInfo, java.lang.management.ThreadInfo.getThreadState, java.lang.Thread$State.ordinal и другие...
        // Доступ к полям: org.apache.logging.log4j.message.ExtendedThreadInformation.threadInfo, org.apache.logging.log4j.message.ExtendedThreadInformation$1.$SwitchMap$java$lang$Thread$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatLock(java.lang.StringBuilder arg0, java.lang.management.LockInfo arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "> (a "
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.management.LockInfo.getIdentityHashCode, java.lang.management.LockInfo.getClassName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatState(java.lang.StringBuilder arg0, java.lang.management.ThreadInfo arg1) {
        // Байткод инструкций: 234
        // Строковые константы: " (on object monitor owned by "", "" Id=", "java.lang.Object" и еще 24
        // Вызовы методов: java.lang.management.ThreadInfo.getThreadState, java.lang.StringBuilder.append, java.lang.Thread$State.ordinal, java.lang.management.ThreadInfo.getLockOwnerName, java.lang.management.ThreadInfo.getLockOwnerId и другие...
        // Доступ к полям: org.apache.logging.log4j.message.ExtendedThreadInformation$1.$SwitchMap$java$lang$Thread$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
