package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/MultiBackgroundInitializer$MultiBackgroundInitializerResults.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MultiBackgroundInitializer$MultiBackgroundInitializerResults {

    // ========== ПОЛЯ ==========
    private final java.util.Map initializers;
    private final java.util.Map resultObjects;
    private final java.util.Map exceptions;

    // ========== МЕТОДЫ ==========

    private MultiBackgroundInitializer$MultiBackgroundInitializerResults(java.util.Map arg0, java.util.Map arg1, java.util.Map arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.initializers, org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.resultObjects, org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.concurrent.BackgroundInitializer getInitializer(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.checkName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getResultObject(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.checkName, java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.resultObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isException(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.checkName, java.util.Map.containsKey
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.lang3.concurrent.ConcurrentException getException(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.checkName, java.util.Map.get
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set initializerNames() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.initializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSuccessful() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.isEmpty
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.exceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private org.apache.commons.lang3.concurrent.BackgroundInitializer checkName(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "No child initializer with name..."
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.NoSuchElementException.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.initializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MultiBackgroundInitializer$MultiBackgroundInitializerResults(java.util.Map arg0, java.util.Map arg1, java.util.Map arg2, org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
