package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/BitSet.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class BitSet implements javafx.collections.ObservableSet {

    // ========== ПОЛЯ ==========
    private static final long[] EMPTY_SET;
    private long[] bits;
    private com.sun.javafx.collections.SetListenerHelper listenerHelper;

    // ========== МЕТОДЫ ==========

    protected BitSet() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.css.BitSet.EMPTY_SET, com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Long.bitCount
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 29
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.BitSet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: com.sun.javafx.css.BitSet.getIndex, java.lang.System.arraycopy, com.sun.javafx.collections.SetListenerHelper.hasListeners, com.sun.javafx.css.BitSet.notifyObservers и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits, com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 107
        // Числовые константы: -1
        // Вызовы методов: com.sun.javafx.css.BitSet.cast, com.sun.javafx.css.BitSet.getIndex, com.sun.javafx.collections.SetListenerHelper.hasListeners, com.sun.javafx.css.BitSet.notifyObservers и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits, com.sun.javafx.css.BitSet.listenerHelper, com.sun.javafx.css.BitSet.EMPTY_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.css.BitSet.cast, com.sun.javafx.css.BitSet.getIndex
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsAll(java.util.Collection arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.Object.getClass и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 202
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.getClass, com.sun.javafx.collections.SetListenerHelper.hasListeners, com.sun.javafx.css.BitSet.getT, com.sun.javafx.css.BitSet.notifyObservers и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits, com.sun.javafx.css.BitSet.EMPTY_SET, com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean retainAll(java.util.Collection arg0) {
        // Байткод инструкций: 194
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.getClass, com.sun.javafx.css.BitSet.clear, com.sun.javafx.collections.SetListenerHelper.hasListeners, com.sun.javafx.css.BitSet.getT, com.sun.javafx.css.BitSet.notifyObservers и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits, com.sun.javafx.css.BitSet.EMPTY_SET, com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean removeAll(java.util.Collection arg0) {
        // Байткод инструкций: 166
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.getClass, com.sun.javafx.collections.SetListenerHelper.hasListeners, com.sun.javafx.css.BitSet.getT, com.sun.javafx.css.BitSet.notifyObservers и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits, com.sun.javafx.css.BitSet.EMPTY_SET, com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.css.BitSet.getT, com.sun.javafx.css.BitSet.notifyObservers и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits, com.sun.javafx.css.BitSet.EMPTY_SET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 35
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Object.getClass и другие...
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract java.lang.Object getT(int arg0);

    protected abstract int getIndex(java.lang.Object arg0);

    protected abstract java.lang.Object cast(java.lang.Object arg0);

    protected long[] getBits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.BitSet.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(javafx.collections.SetChangeListener arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.collections.SetListenerHelper.addListener
        // Доступ к полям: com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.collections.SetChangeListener arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.collections.SetListenerHelper.removeListener
        // Доступ к полям: com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.collections.SetListenerHelper.addListener
        // Доступ к полям: com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.collections.SetListenerHelper.removeListener
        // Доступ к полям: com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyObservers(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.collections.SetListenerHelper.hasListeners, com.sun.javafx.css.BitSet$Change.<init>, com.sun.javafx.collections.SetListenerHelper.fireValueChangedEvent
        // Доступ к полям: com.sun.javafx.css.BitSet.listenerHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
