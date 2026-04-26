package org.apache.commons.lang3.event;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/event/EventListenerSupport.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class EventListenerSupport implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3593265990380473632;
    private java.util.List listeners;
    private transient java.lang.Object proxy;
    private transient java.lang.Object[] prototypeArray;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.event.EventListenerSupport create(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.event.EventListenerSupport.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public EventListenerSupport(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, org.apache.commons.lang3.event.EventListenerSupport.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EventListenerSupport(java.lang.Class arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "Listener interface cannot be n...", "ClassLoader cannot be null.", "Class {0} is not an interface"
        // Вызовы методов: org.apache.commons.lang3.event.EventListenerSupport.<init>, org.apache.commons.lang3.Validate.notNull, java.lang.Class.isInterface, java.lang.Class.getName, org.apache.commons.lang3.Validate.isTrue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private EventListenerSupport() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.CopyOnWriteArrayList.<init>
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object fire() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.event.EventListenerSupport.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "Listener object cannot be null..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.util.List.add, java.util.List.contains
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getListenerCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void removeListener(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Listener object cannot be null..."
        // Вызовы методов: org.apache.commons.lang3.Validate.notNull, java.util.List.remove
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object[] getListeners() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.toArray
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners, org.apache.commons.lang3.event.EventListenerSupport.prototypeArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.ArrayList.<init>, java.io.ByteArrayOutputStream.<init>, java.io.ObjectOutputStream.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners, org.apache.commons.lang3.event.EventListenerSupport.prototypeArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.ObjectInputStream.readObject, java.util.concurrent.CopyOnWriteArrayList.<init>, java.lang.Object.getClass, java.lang.Class.getComponentType, java.lang.Thread.currentThread
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initializeTransientFields(java.lang.Class arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.reflect.Array.newInstance, org.apache.commons.lang3.event.EventListenerSupport.createProxy
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.prototypeArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void createProxy(java.lang.Class arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.event.EventListenerSupport.createInvocationHandler, java.lang.reflect.Proxy.newProxyInstance, java.lang.Class.cast
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.proxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.reflect.InvocationHandler createInvocationHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.event.EventListenerSupport$ProxyInvocationHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$000(org.apache.commons.lang3.event.EventListenerSupport arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.event.EventListenerSupport.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
