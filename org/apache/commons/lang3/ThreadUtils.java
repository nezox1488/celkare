package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/ThreadUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThreadUtils {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.lang3.ThreadUtils$AlwaysTruePredicate ALWAYS_TRUE_PREDICATE;

    // ========== МЕТОДЫ ==========

    public static java.lang.Thread findThreadById(long arg0, java.lang.ThreadGroup arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "The thread group must not be n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.ThreadUtils.findThreadById, java.lang.Thread.getThreadGroup, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Thread findThreadById(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "The thread group name must not..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.ThreadUtils.findThreadById, java.lang.Thread.getThreadGroup, java.lang.ThreadGroup.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreadsByName(java.lang.String arg0, java.lang.ThreadGroup arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils$NamePredicate.<init>, org.apache.commons.lang3.ThreadUtils.findThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreadsByName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "The thread name must not be nu...", "The thread group name must not..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.ThreadUtils$NamePredicate.<init>, org.apache.commons.lang3.ThreadUtils.findThreadGroups, java.util.Collection.isEmpty, java.util.Collections.emptyList и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreadGroupsByName(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils$NamePredicate.<init>, org.apache.commons.lang3.ThreadUtils.findThreadGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection getAllThreadGroups() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils.findThreadGroups
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils.ALWAYS_TRUE_PREDICATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ThreadGroup getSystemThreadGroup() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getThreadGroup, java.lang.ThreadGroup.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection getAllThreads() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils.findThreads
        // Доступ к полям: org.apache.commons.lang3.ThreadUtils.ALWAYS_TRUE_PREDICATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreadsByName(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils$NamePredicate.<init>, org.apache.commons.lang3.ThreadUtils.findThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Thread findThreadById(long arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils$ThreadIdPredicate.<init>, org.apache.commons.lang3.ThreadUtils.findThreads, java.util.Collection.isEmpty, java.util.Collection.iterator, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ThreadUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Collection findThreads(org.apache.commons.lang3.ThreadUtils$ThreadPredicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils.getSystemThreadGroup, org.apache.commons.lang3.ThreadUtils.findThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreadGroups(org.apache.commons.lang3.ThreadUtils$ThreadGroupPredicate arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.ThreadUtils.getSystemThreadGroup, org.apache.commons.lang3.ThreadUtils.findThreadGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreads(java.lang.ThreadGroup arg0, boolean arg1, org.apache.commons.lang3.ThreadUtils$ThreadPredicate arg2) {
        // Байткод инструкций: 68
        // Строковые константы: "The group must not be null", "The predicate must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.ThreadGroup.activeCount, java.lang.ThreadGroup.enumerate, java.util.ArrayList.<init>, org.apache.commons.lang3.ThreadUtils$ThreadPredicate.test и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection findThreadGroups(java.lang.ThreadGroup arg0, boolean arg1, org.apache.commons.lang3.ThreadUtils$ThreadGroupPredicate arg2) {
        // Байткод инструкций: 68
        // Строковые константы: "The group must not be null", "The predicate must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.ThreadGroup.activeGroupCount, java.lang.ThreadGroup.enumerate, java.util.ArrayList.<init>, org.apache.commons.lang3.ThreadUtils$ThreadGroupPredicate.test и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
