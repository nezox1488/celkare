package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUService.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ICUService extends com.ibm.icu.impl.ICUNotifier {

    // ========== ПОЛЯ ==========
    protected final java.lang.String name;
    private static final boolean DEBUG;
    private final com.ibm.icu.impl.ICURWLock factoryLock;
    private final java.util.List factories;
    private int defaultSize;
    private java.util.Map cache;
    private java.util.Map idcache;
    private com.ibm.icu.impl.ICUService$LocaleRef dnref;

    // ========== МЕТОДЫ ==========

    public ICUService() {
        // Байткод инструкций: 19
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.ICUNotifier.<init>, com.ibm.icu.impl.ICURWLock.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock, com.ibm.icu.impl.ICUService.factories, com.ibm.icu.impl.ICUService.defaultSize, com.ibm.icu.impl.ICUService.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ICUService(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.ICUNotifier.<init>, com.ibm.icu.impl.ICURWLock.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock, com.ibm.icu.impl.ICUService.factories, com.ibm.icu.impl.ICUService.defaultSize, com.ibm.icu.impl.ICUService.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.ICUService.createKey, com.ibm.icu.impl.ICUService.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "descriptor must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.ICUService.createKey, com.ibm.icu.impl.ICUService.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getKey(com.ibm.icu.impl.ICUService$Key arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUService.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getKey(com.ibm.icu.impl.ICUService$Key arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUService.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getKey(com.ibm.icu.impl.ICUService$Key arg0, java.lang.String[] arg1, com.ibm.icu.impl.ICUService$Factory arg2) {
        // Байткод инструкций: 436
        // Строковые константы: "Service: ", " key: ", "Service " и еще 21
        // Вызовы методов: java.util.List.size, com.ibm.icu.impl.ICUService.handleDefault, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.impl.ICUService$Key.canonicalID и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUService.factories, com.ibm.icu.impl.ICUService.DEBUG, java.lang.System.out, com.ibm.icu.impl.ICUService.name, com.ibm.icu.impl.ICUService.factoryLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object handleDefault(com.ibm.icu.impl.ICUService$Key arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getVisibleIDs() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUService.getVisibleIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getVisibleIDs(java.lang.String arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.impl.ICUService.getVisibleIDMap, java.util.Map.keySet, com.ibm.icu.impl.ICUService.createKey, java.util.Set.size, java.util.HashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getVisibleIDMap() {
        // Байткод инструкций: 69
        // Вызовы методов: com.ibm.icu.impl.ICURWLock.acquireRead, java.util.HashMap.<init>, java.util.List.size, java.util.List.listIterator, java.util.ListIterator.hasPrevious и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUService.idcache, com.ibm.icu.impl.ICUService.factoryLock, com.ibm.icu.impl.ICUService.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.impl.ICUService.getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(java.lang.String arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.impl.ICUService.getVisibleIDMap, java.util.Map.get, com.ibm.icu.impl.ICUService$Factory.getDisplayName, com.ibm.icu.impl.ICUService.createKey, com.ibm.icu.impl.ICUService$Key.fallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap getDisplayNames() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.impl.ICUService.getDisplayNames
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap getDisplayNames(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUService.getDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap getDisplayNames(com.ibm.icu.util.ULocale arg0, java.util.Comparator arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUService.getDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap getDisplayNames(com.ibm.icu.util.ULocale arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUService.getDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.SortedMap getDisplayNames(com.ibm.icu.util.ULocale arg0, java.util.Comparator arg1, java.lang.String arg2) {
        // Байткод инструкций: 141
        // Вызовы методов: com.ibm.icu.impl.ICUService$LocaleRef.get, java.util.TreeMap.<init>, com.ibm.icu.impl.ICUService.getVisibleIDMap, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUService.dnref
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List factories() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.impl.ICURWLock.acquireRead, java.util.ArrayList.<init>, com.ibm.icu.impl.ICURWLock.releaseRead
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock, com.ibm.icu.impl.ICUService.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUService$Factory registerObject(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUService.registerObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.ICUService$Factory registerObject(java.lang.Object arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.ICUService.createKey, com.ibm.icu.impl.ICUService$Key.canonicalID, com.ibm.icu.impl.ICUService$SimpleFactory.<init>, com.ibm.icu.impl.ICUService.registerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.impl.ICUService$Factory registerFactory(com.ibm.icu.impl.ICUService$Factory arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.ICURWLock.acquireWrite, java.util.List.add, com.ibm.icu.impl.ICUService.clearCaches, com.ibm.icu.impl.ICURWLock.releaseWrite
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock, com.ibm.icu.impl.ICUService.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean unregisterFactory(com.ibm.icu.impl.ICUService$Factory arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.ICURWLock.acquireWrite, java.util.List.remove, com.ibm.icu.impl.ICUService.clearCaches, com.ibm.icu.impl.ICURWLock.releaseWrite
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock, com.ibm.icu.impl.ICUService.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void reset() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.ICURWLock.acquireWrite, com.ibm.icu.impl.ICUService.reInitializeFactories, com.ibm.icu.impl.ICUService.clearCaches, com.ibm.icu.impl.ICURWLock.releaseWrite, com.ibm.icu.impl.ICUService.notifyChanged
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void reInitializeFactories() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.ibm.icu.impl.ICUService.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDefault() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.ibm.icu.impl.ICUService.factories, com.ibm.icu.impl.ICUService.defaultSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void markDefault() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.ibm.icu.impl.ICUService.factories, com.ibm.icu.impl.ICUService.defaultSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.ICUService$Key createKey(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.ICUService$Key.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void clearCaches() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.ICUService.cache, com.ibm.icu.impl.ICUService.idcache, com.ibm.icu.impl.ICUService.dnref
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void clearServiceCache() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.ICUService.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean acceptsListener(java.util.EventListener arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void notifyListener(java.util.EventListener arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUService$ServiceListener.serviceChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String stats() {
        // Байткод инструкций: 12
        // Строковые константы: "no stats"
        // Вызовы методов: com.ibm.icu.impl.ICURWLock.resetStats, com.ibm.icu.impl.ICURWLock$Stats.toString
        // Доступ к полям: com.ibm.icu.impl.ICUService.factoryLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUService.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "{", "}"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.ICUService.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
