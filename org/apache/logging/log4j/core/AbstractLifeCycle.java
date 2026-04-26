package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/AbstractLifeCycle.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AbstractLifeCycle implements org.apache.logging.log4j.core.LifeCycle2 {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_STOP_TIMEOUT = 0;
    public static final java.util.concurrent.TimeUnit DEFAULT_STOP_TIMEUNIT;
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private volatile org.apache.logging.log4j.core.LifeCycle$State state;

    // ========== МЕТОДЫ ==========

    public AbstractLifeCycle() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static org.apache.logging.log4j.Logger getStatusLogger() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean equalsImpl(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.core.LifeCycle.getState
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.LifeCycle$State getState() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int hashCodeImpl() {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.LifeCycle$State.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isInitialized() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state, org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStarted() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state, org.apache.logging.log4j.core.LifeCycle$State.STARTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStarting() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state, org.apache.logging.log4j.core.LifeCycle$State.STARTING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStopped() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state, org.apache.logging.log4j.core.LifeCycle$State.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStopping() {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state, org.apache.logging.log4j.core.LifeCycle$State.STOPPING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setStarted() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.setState
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.STARTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setStarting() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.setState
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.STARTING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setState(org.apache.logging.log4j.core.LifeCycle$State arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setStopped() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.setState
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.STOPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setStopping() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.setState
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.STOPPING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.INITIALIZED, org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.setStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.stop
        // Доступ к полям: org.apache.logging.log4j.core.AbstractLifeCycle.DEFAULT_STOP_TIMEUNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean stop(java.util.concurrent.Future arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.concurrent.Future.isCancelled, java.util.concurrent.Future.isDone, java.util.concurrent.Future.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.logging.log4j.core.LifeCycle$State.STOPPED, org.apache.logging.log4j.core.AbstractLifeCycle.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
