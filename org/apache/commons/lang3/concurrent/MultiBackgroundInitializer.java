package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/MultiBackgroundInitializer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MultiBackgroundInitializer extends org.apache.commons.lang3.concurrent.BackgroundInitializer {

    // ========== ПОЛЯ ==========
    private final java.util.Map childInitializers;

    // ========== МЕТОДЫ ==========

    public MultiBackgroundInitializer() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.childInitializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MultiBackgroundInitializer(java.util.concurrent.ExecutorService arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.BackgroundInitializer.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.childInitializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addInitializer(java.lang.String arg0, org.apache.commons.lang3.concurrent.BackgroundInitializer arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "Name of child initializer must...", "Child initializer must not be ...", "addInitializer() must not be c..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.isStarted, java.lang.IllegalStateException.<init>, java.util.Map.put
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.childInitializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getTaskCount() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.lang3.concurrent.BackgroundInitializer.getTaskCount
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.childInitializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected org.apache.commons.lang3.concurrent.MultiBackgroundInitializer$MultiBackgroundInitializerResults initialize() throws java.lang.Exception {
        // Байткод инструкций: 101
        // Вызовы методов: java.util.HashMap.<init>, org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.getActiveExecutor, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.childInitializers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object initialize() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.commons.lang3.concurrent.MultiBackgroundInitializer.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
