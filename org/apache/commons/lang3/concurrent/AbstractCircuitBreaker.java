package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/AbstractCircuitBreaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractCircuitBreaker implements org.apache.commons.lang3.concurrent.CircuitBreaker {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PROPERTY_NAME = "open";
    protected final java.util.concurrent.atomic.AtomicReference state;
    private final java.beans.PropertyChangeSupport changeSupport;

    // ========== МЕТОДЫ ==========

    public AbstractCircuitBreaker() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicReference.<init>, java.beans.PropertyChangeSupport.<init>
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.CLOSED, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.state, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.changeSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.isOpen
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isClosed() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean checkState();

    public abstract boolean incrementAndCheckState(java.lang.Object arg0);

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.changeState
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void open() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.changeState
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static boolean isOpen(org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.OPEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void changeState(org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "open"
        // Вызовы методов: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.oppositeState, java.util.concurrent.atomic.AtomicReference.compareAndSet, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.isOpen, java.beans.PropertyChangeSupport.firePropertyChange
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.state, org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.changeSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addChangeListener(java.beans.PropertyChangeListener arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.beans.PropertyChangeSupport.addPropertyChangeListener
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.changeSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeChangeListener(java.beans.PropertyChangeListener arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.beans.PropertyChangeSupport.removePropertyChangeListener
        // Доступ к полям: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker.changeSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
