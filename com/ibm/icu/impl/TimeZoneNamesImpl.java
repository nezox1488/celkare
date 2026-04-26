package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneNamesImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TimeZoneNamesImpl extends com.ibm.icu.text.TimeZoneNames {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -2179814848495897472;
    private static final java.lang.String ZONE_STRINGS_BUNDLE = "zoneStrings";
    private static final java.lang.String MZ_PREFIX = "meta:";
    private static volatile java.util.Set METAZONE_IDS;
    private static final com.ibm.icu.impl.TimeZoneNamesImpl$TZ2MZsCache TZ_TO_MZS_CACHE;
    private static final com.ibm.icu.impl.TimeZoneNamesImpl$MZ2TZsCache MZ_TO_TZS_CACHE;
    private transient com.ibm.icu.impl.ICUResourceBundle _zoneStrings;
    private transient java.util.concurrent.ConcurrentHashMap _mzNamesMap;
    private transient java.util.concurrent.ConcurrentHashMap _tzNamesMap;
    private transient boolean _namesFullyLoaded;
    private transient com.ibm.icu.impl.TextTrieMap _namesTrie;
    private transient boolean _namesTrieFullyLoaded;
    private static final java.util.regex.Pattern LOC_EXCLUSION_PATTERN;

    // ========== МЕТОДЫ ==========

    public TimeZoneNamesImpl(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames.<init>, com.ibm.icu.impl.TimeZoneNamesImpl.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getAvailableMetaZoneIDs() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getAvailableMetaZoneIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set _getAvailableMetaZoneIDs() {
        // Байткод инструкций: 38
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "metaZones", "mapTimezones"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl.METAZONE_IDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getAvailableMetaZoneIDs(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getAvailableMetaZoneIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Set _getAvailableMetaZoneIDs(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.length, java.util.Collections.emptySet, com.ibm.icu.impl.TimeZoneNamesImpl$TZ2MZsCache.getInstance, java.util.List.isEmpty, java.util.List.size
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl.TZ_TO_MZS_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMetaZoneID(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getMetaZoneID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String _getMetaZoneID(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl$TZ2MZsCache.getInstance, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl.TZ_TO_MZS_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getReferenceZoneID(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl._getReferenceZoneID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String _getReferenceZoneID(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "001"
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl$MZ2TZsCache.getInstance, java.util.Map.isEmpty, java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl.MZ_TO_TZS_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMetaZoneDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl.loadMetaZoneNames, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getTimeZoneDisplayName(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl.loadTimeZoneNames, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExemplarLocationName(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl.loadTimeZoneNames, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.getName
        // Доступ к полям: com.ibm.icu.text.TimeZoneNames$NameType.EXEMPLAR_LOCATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.util.Collection find(java.lang.CharSequence arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 90
        // Строковые константы: "bad input text or range"
        // Вызовы методов: java.lang.CharSequence.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler.<init>, com.ibm.icu.impl.TimeZoneNamesImpl.doFind, com.ibm.icu.impl.TimeZoneNamesImpl.addAllNamesIntoTrie и другие...
        // Доступ к полям: com.ibm.icu.util.TimeZone$SystemTimeZoneType.CANONICAL, com.ibm.icu.impl.TimeZoneNamesImpl._tzNamesMap, com.ibm.icu.impl.TimeZoneNamesImpl._namesTrieFullyLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Collection doFind(com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler.resetResults, com.ibm.icu.impl.TextTrieMap.find, com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler.getMaxMatchLen, java.lang.CharSequence.length, com.ibm.icu.impl.TimeZoneNamesImpl$NameSearchHandler.getMatches
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._namesTrie, com.ibm.icu.impl.TimeZoneNamesImpl._namesTrieFullyLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void loadAllDisplayNames() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl.internalLoadAllDisplayNames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getDisplayNames(java.lang.String arg0, com.ibm.icu.text.TimeZoneNames$NameType[] arg1, long arg2, java.lang.String[] arg3, int arg4) {
        // Байткод инструкций: 68
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl.loadTimeZoneNames, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.getName, com.ibm.icu.impl.TimeZoneNamesImpl.getMetaZoneID, com.ibm.icu.impl.TimeZoneNamesImpl.loadMetaZoneNames и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.EMPTY_ZNAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void internalLoadAllDisplayNames() {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.<init>, com.ibm.icu.impl.TimeZoneNamesImpl$ZoneStringsLoader.load
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._namesFullyLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addAllNamesIntoTrie() {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._tzNamesMap, com.ibm.icu.impl.TimeZoneNamesImpl._namesTrie, com.ibm.icu.impl.TimeZoneNamesImpl._mzNamesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initialize(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "zoneStrings"
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, com.ibm.icu.impl.ICUResourceBundle.get, java.util.concurrent.ConcurrentHashMap.<init>, com.ibm.icu.impl.TextTrieMap.<init>, com.ibm.icu.util.TimeZone.getDefault
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._zoneStrings, com.ibm.icu.impl.TimeZoneNamesImpl._tzNamesMap, com.ibm.icu.impl.TimeZoneNamesImpl._mzNamesMap, com.ibm.icu.impl.TimeZoneNamesImpl._namesFullyLoaded, com.ibm.icu.impl.TimeZoneNamesImpl._namesTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void loadStrings(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneNamesImpl.loadTimeZoneNames, com.ibm.icu.impl.TimeZoneNamesImpl.getAvailableMetaZoneIDs, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getULocale, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._zoneStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.ObjectInputStream.readObject, com.ibm.icu.impl.TimeZoneNamesImpl.initialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized com.ibm.icu.impl.TimeZoneNamesImpl$ZNames loadMetaZoneNames(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.<init>, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.loadMetaZone, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.access$600, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.createMetaZoneAndPutInCache
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._mzNamesMap, com.ibm.icu.impl.TimeZoneNamesImpl._zoneStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized com.ibm.icu.impl.TimeZoneNamesImpl$ZNames loadTimeZoneNames(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.<init>, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.loadTimeZone, com.ibm.icu.impl.TimeZoneNamesImpl$ZNamesLoader.access$600, com.ibm.icu.impl.TimeZoneNamesImpl$ZNames.createTimeZoneAndPutInCache
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._tzNamesMap, com.ibm.icu.impl.TimeZoneNamesImpl._zoneStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getDefaultExemplarLocationName(java.lang.String arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.String.length, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.lang.String.lastIndexOf, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl.LOC_EXCLUSION_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.ICUResourceBundle access$300(com.ibm.icu.impl.TimeZoneNamesImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._zoneStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ConcurrentHashMap access$500(com.ibm.icu.impl.TimeZoneNamesImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._mzNamesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ConcurrentHashMap access$700(com.ibm.icu.impl.TimeZoneNamesImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneNamesImpl._tzNamesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
