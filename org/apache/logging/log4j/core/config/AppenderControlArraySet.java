package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/AppenderControlArraySet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AppenderControlArraySet {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicReference appenderArray;

    // ========== МЕТОДЫ ==========

    public AppenderControlArraySet() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(org.apache.logging.log4j.core.config.AppenderControl arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.logging.log4j.core.config.AppenderControl.equals, java.util.Arrays.copyOf, java.util.concurrent.atomic.AtomicReference.compareAndSet и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.config.AppenderControl remove(java.lang.String arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.logging.log4j.core.config.AppenderControl.getAppenderName, java.util.Objects.equals, org.apache.logging.log4j.core.config.AppenderControlArraySet.removeElementAt, java.util.concurrent.atomic.AtomicReference.compareAndSet
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.config.AppenderControl[] removeElementAt(int arg0, org.apache.logging.log4j.core.config.AppenderControl[] arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Arrays.copyOf, java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map asMap() {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.HashMap.<init>, java.util.concurrent.atomic.AtomicReference.get, org.apache.logging.log4j.core.config.AppenderControl.getAppenderName, org.apache.logging.log4j.core.config.AppenderControl.getAppender, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.AppenderControl[] clear() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.getAndSet
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.config.AppenderControl[] get() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControlArraySet.appenderArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
