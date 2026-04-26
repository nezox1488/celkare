package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TimeZoneGenericNames.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TimeZoneGenericNames implements java.io.Serializable, com.ibm.icu.util.Freezable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2729910342063468417;
    private final com.ibm.icu.util.ULocale _locale;
    private com.ibm.icu.text.TimeZoneNames _tznames;
    private volatile transient boolean _frozen;
    private transient java.lang.String _region;
    private transient java.lang.ref.WeakReference _localeDisplayNamesRef;
    private transient java.text.MessageFormat[] _patternFormatters;
    private transient java.util.concurrent.ConcurrentHashMap _genericLocationNamesMap;
    private transient java.util.concurrent.ConcurrentHashMap _genericPartialLocationNamesMap;
    private transient com.ibm.icu.impl.TextTrieMap _gnamesTrie;
    private transient boolean _gnamesTrieFullyLoaded;
    private static com.ibm.icu.impl.TimeZoneGenericNames$Cache GENERIC_NAMES_CACHE;
    private static final long DST_CHECK_RANGE = 15897600000;
    private static final com.ibm.icu.text.TimeZoneNames$NameType[] GENERIC_NON_LOCATION_TYPES;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public TimeZoneGenericNames(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.TimeZoneNames arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.TimeZoneGenericNames.init
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._locale, com.ibm.icu.impl.TimeZoneGenericNames._tznames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init() {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames.getInstance, java.util.concurrent.ConcurrentHashMap.<init>, com.ibm.icu.impl.TextTrieMap.<init>, com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._tznames, com.ibm.icu.impl.TimeZoneGenericNames._locale, com.ibm.icu.impl.TimeZoneGenericNames._genericLocationNamesMap, com.ibm.icu.impl.TimeZoneGenericNames._genericPartialLocationNamesMap, com.ibm.icu.impl.TimeZoneGenericNames._gnamesTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TimeZoneGenericNames(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.TimeZoneGenericNames getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.ULocale.getBaseName, com.ibm.icu.impl.TimeZoneGenericNames$Cache.getInstance
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames.GENERIC_NAMES_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType arg1, long arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.ordinal, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.impl.TimeZoneGenericNames.getGenericLocationName, com.ibm.icu.impl.TimeZoneGenericNames.formatGenericNonLocationName
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$1.$SwitchMap$com$ibm$icu$impl$TimeZoneGenericNames$GenericNameType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getGenericLocationName(java.lang.String arg0) {
        // Байткод инструкций: 134
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.length, java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.util.Output.<init>, com.ibm.icu.impl.ZoneMeta.getCanonicalCountry, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._genericLocationNamesMap, com.ibm.icu.util.Output.value, com.ibm.icu.impl.TimeZoneGenericNames$Pattern.REGION_FORMAT, com.ibm.icu.impl.TimeZoneGenericNames._tznames, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.LOCATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.TimeZoneGenericNames setFormatPattern(com.ibm.icu.impl.TimeZoneGenericNames$Pattern arg0, java.lang.String arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "Attempt to modify frozen objec..."
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames.isFrozen, java.lang.UnsupportedOperationException.<init>, java.util.concurrent.ConcurrentHashMap.isEmpty, java.util.concurrent.ConcurrentHashMap.<init>, com.ibm.icu.impl.TimeZoneGenericNames$Pattern.values и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._genericLocationNamesMap, com.ibm.icu.impl.TimeZoneGenericNames._genericPartialLocationNamesMap, com.ibm.icu.impl.TimeZoneGenericNames._gnamesTrie, com.ibm.icu.impl.TimeZoneGenericNames._gnamesTrieFullyLoaded, com.ibm.icu.impl.TimeZoneGenericNames._patternFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatGenericNonLocationName(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType arg1, long arg2) {
        // Байткод инструкций: 284
        // Числовые константы: 15897600000, 15897600000, 15897600000, 15897600000
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.text.TimeZoneNames.getTimeZoneDisplayName, com.ibm.icu.text.TimeZoneNames.getMetaZoneID, com.ibm.icu.util.TimeZone.getOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames.$assertionsDisabled, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.LONG, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.SHORT, com.ibm.icu.text.TimeZoneNames$NameType.LONG_GENERIC, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_GENERIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.lang.String formatPattern(com.ibm.icu.impl.TimeZoneGenericNames$Pattern arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "zoneStrings/"
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames$Pattern.values, com.ibm.icu.impl.TimeZoneGenericNames$Pattern.ordinal, com.ibm.icu.impl.ICUResourceBundle.getBundleInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._patternFormatters, com.ibm.icu.impl.TimeZoneGenericNames._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized com.ibm.icu.text.LocaleDisplayNames getLocaleDisplayNames() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.ref.WeakReference.get, com.ibm.icu.text.LocaleDisplayNames.getInstance, java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._localeDisplayNamesRef, com.ibm.icu.impl.TimeZoneGenericNames._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void loadStrings(java.lang.String arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.String.length, com.ibm.icu.impl.TimeZoneGenericNames.getGenericLocationName, com.ibm.icu.text.TimeZoneNames.getAvailableMetaZoneIDs, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._tznames, com.ibm.icu.impl.TimeZoneGenericNames.GENERIC_NON_LOCATION_TYPES, com.ibm.icu.text.TimeZoneNames$NameType.LONG_GENERIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized java.lang.String getTargetRegion() {
        // Байткод инструкций: 31
        // Строковые константы: "001"
        // Вызовы методов: com.ibm.icu.util.ULocale.getCountry, java.lang.String.length, com.ibm.icu.util.ULocale.addLikelySubtags
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._region, com.ibm.icu.impl.TimeZoneGenericNames._locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getPartialLocationName(java.lang.String arg0, java.lang.String arg1, boolean arg2, java.lang.String arg3) {
        // Байткод инструкций: 144
        // Строковые константы: "L", "S", "&" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.impl.ZoneMeta.getCanonicalCountry и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._genericPartialLocationNamesMap, com.ibm.icu.impl.TimeZoneGenericNames._tznames, com.ibm.icu.impl.TimeZoneGenericNames$Pattern.FALLBACK_FORMAT, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.LONG, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.TimeZoneGenericNames$GenericMatchInfo findBestMatch(java.lang.String arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 108
        // Строковые константы: "bad input text or range"
        // Вызовы методов: java.lang.String.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.TimeZoneGenericNames.findTimeZoneNames, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericMatchInfo.timeType, com.ibm.icu.text.TimeZoneFormat$TimeType.STANDARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection find(java.lang.String arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 60
        // Строковые константы: "bad input text or range"
        // Вызовы методов: java.lang.String.length, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.TimeZoneGenericNames.findLocal, com.ibm.icu.impl.TimeZoneGenericNames.findTimeZoneNames, java.util.Collection.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.TimeZoneGenericNames$GenericMatchInfo createGenericMatchInfo(com.ibm.icu.text.TimeZoneNames$MatchInfo arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "Unexpected MatchInfo name type..."
        // Вызовы методов: com.ibm.icu.text.TimeZoneNames$MatchInfo.nameType, com.ibm.icu.text.TimeZoneNames$NameType.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$TimeType.UNKNOWN, com.ibm.icu.impl.TimeZoneGenericNames$1.$SwitchMap$com$ibm$icu$text$TimeZoneNames$NameType, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.LONG, com.ibm.icu.text.TimeZoneFormat$TimeType.STANDARD, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Collection findTimeZoneNames(java.lang.String arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.EnumSet.noneOf, java.util.EnumSet.contains, java.util.EnumSet.add, java.util.EnumSet.isEmpty, com.ibm.icu.text.TimeZoneNames.find
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.LONG, com.ibm.icu.text.TimeZoneNames$NameType.LONG_GENERIC, com.ibm.icu.text.TimeZoneNames$NameType.LONG_STANDARD, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameType.SHORT, com.ibm.icu.text.TimeZoneNames$NameType.SHORT_GENERIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized java.util.Collection findLocal(java.lang.String arg0, int arg1, java.util.EnumSet arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler.<init>, com.ibm.icu.impl.TextTrieMap.find, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler.getMaxMatchLen, java.lang.String.length, com.ibm.icu.impl.TimeZoneGenericNames$GenericNameSearchHandler.getMatches и другие...
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._gnamesTrie, com.ibm.icu.impl.TimeZoneGenericNames._gnamesTrieFullyLoaded, com.ibm.icu.util.TimeZone$SystemTimeZoneType.CANONICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.impl.TimeZoneGenericNames.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.TimeZoneGenericNames freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.TimeZoneGenericNames cloneAsThawed() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.clone
        // Доступ к полям: com.ibm.icu.impl.TimeZoneGenericNames._frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    TimeZoneGenericNames(com.ibm.icu.util.ULocale arg0, com.ibm.icu.impl.TimeZoneGenericNames$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.TimeZoneGenericNames.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
