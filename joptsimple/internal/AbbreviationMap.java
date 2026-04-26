package joptsimple.internal;

// Декомпилировано с демаппингом из: joptsimple/internal/AbbreviationMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AbbreviationMap implements joptsimple.internal.OptionNameMap {

    // ========== ПОЛЯ ==========
    private final java.util.Map children;
    private java.lang.String key;
    private java.lang.Object value;
    private int keysBeyond;

    // ========== МЕТОДЫ ==========

    public AbbreviationMap() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.TreeMap.<init>
        // Доступ к полям: joptsimple.internal.AbbreviationMap.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean contains(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: joptsimple.internal.AbbreviationMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.String arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: joptsimple.internal.AbbreviationMap.charsOf, java.lang.Character.valueOf, java.util.Map.get
        // Доступ к полям: joptsimple.internal.AbbreviationMap.children, joptsimple.internal.AbbreviationMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.length, java.lang.IllegalArgumentException.<init>, joptsimple.internal.AbbreviationMap.charsOf, joptsimple.internal.AbbreviationMap.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.lang.Iterable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, joptsimple.internal.AbbreviationMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean add(char[] arg0, java.lang.Object arg1, int arg2, int arg3) {
        // Байткод инструкций: 90
        // Вызовы методов: java.lang.String.<init>, java.lang.Character.valueOf, java.util.Map.get, joptsimple.internal.AbbreviationMap.<init>, java.util.Map.put и другие...
        // Доступ к полям: joptsimple.internal.AbbreviationMap.value, joptsimple.internal.AbbreviationMap.key, joptsimple.internal.AbbreviationMap.children, joptsimple.internal.AbbreviationMap.keysBeyond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void remove(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.String.length, java.lang.IllegalArgumentException.<init>, joptsimple.internal.AbbreviationMap.charsOf, joptsimple.internal.AbbreviationMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean remove(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: joptsimple.internal.AbbreviationMap.removeAtEndOfKey, java.lang.Character.valueOf, java.util.Map.get, joptsimple.internal.AbbreviationMap.remove, java.util.Map.remove и другие...
        // Доступ к полям: joptsimple.internal.AbbreviationMap.children, joptsimple.internal.AbbreviationMap.keysBeyond, joptsimple.internal.AbbreviationMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setValueToThatOfOnlyChild() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: joptsimple.internal.AbbreviationMap.children, joptsimple.internal.AbbreviationMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeAtEndOfKey() {
        // Байткод инструкций: 23
        // Вызовы методов: joptsimple.internal.AbbreviationMap.setValueToThatOfOnlyChild
        // Доступ к полям: joptsimple.internal.AbbreviationMap.key, joptsimple.internal.AbbreviationMap.keysBeyond, joptsimple.internal.AbbreviationMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map toJavaUtilMap() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.TreeMap.<init>, joptsimple.internal.AbbreviationMap.addToMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addToMappings(java.util.Map arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Map.put, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: joptsimple.internal.AbbreviationMap.key, joptsimple.internal.AbbreviationMap.value, joptsimple.internal.AbbreviationMap.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static char[] charsOf(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.length, java.lang.String.getChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
