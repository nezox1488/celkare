package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ZoneMeta.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ZoneMeta {

    // ========== ПОЛЯ ==========
    private static final boolean ASSERT = 0;
    private static final java.lang.String ZONEINFORESNAME = "zoneinfo64";
    private static final java.lang.String kREGIONS = "Regions";
    private static final java.lang.String kZONES = "Zones";
    private static final java.lang.String kNAMES = "Names";
    private static final java.lang.String kGMT_ID = "GMT";
    private static final java.lang.String kCUSTOM_TZ_PREFIX = "GMT";
    private static final java.lang.String kWorld = "001";
    private static java.lang.ref.SoftReference REF_SYSTEM_ZONES;
    private static java.lang.ref.SoftReference REF_CANONICAL_SYSTEM_ZONES;
    private static java.lang.ref.SoftReference REF_CANONICAL_SYSTEM_LOCATION_ZONES;
    private static java.lang.String[] ZONEIDS;
    private static com.ibm.icu.impl.ICUCache CANONICAL_ID_CACHE;
    private static com.ibm.icu.impl.ICUCache REGION_CACHE;
    private static com.ibm.icu.impl.ICUCache SINGLE_COUNTRY_CACHE;
    private static final com.ibm.icu.impl.ZoneMeta$SystemTimeZoneCache SYSTEM_ZONE_CACHE;
    private static final int kMAX_CUSTOM_HOUR = 23;
    private static final int kMAX_CUSTOM_MIN = 59;
    private static final int kMAX_CUSTOM_SEC = 59;
    private static final com.ibm.icu.impl.ZoneMeta$CustomTimeZoneCache CUSTOM_ZONE_CACHE;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ZoneMeta() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized java.util.Set getSystemZIDs() {
        // Байткод инструкций: 57
        // Строковые константы: "Etc/Unknown"
        // Вызовы методов: java.lang.ref.SoftReference.get, java.util.TreeSet.<init>, com.ibm.icu.impl.ZoneMeta.getZoneIDs, java.lang.String.equals, java.util.Set.add и другие...
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.REF_SYSTEM_ZONES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized java.util.Set getCanonicalSystemZIDs() {
        // Байткод инструкций: 64
        // Строковые константы: "Etc/Unknown"
        // Вызовы методов: java.lang.ref.SoftReference.get, java.util.TreeSet.<init>, com.ibm.icu.impl.ZoneMeta.getZoneIDs, java.lang.String.equals, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID и другие...
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.REF_CANONICAL_SYSTEM_ZONES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized java.util.Set getCanonicalSystemLocationZIDs() {
        // Байткод инструкций: 73
        // Строковые константы: "Etc/Unknown", "001"
        // Вызовы методов: java.lang.ref.SoftReference.get, java.util.TreeSet.<init>, com.ibm.icu.impl.ZoneMeta.getZoneIDs, java.lang.String.equals, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID и другие...
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.REF_CANONICAL_SYSTEM_LOCATION_ZONES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getAvailableIDs(com.ibm.icu.util.TimeZone$SystemTimeZoneType arg0, java.lang.String arg1, java.lang.Integer arg2) {
        // Байткод инструкций: 96
        // Строковые константы: "Unknown SystemTimeZoneType"
        // Вызовы методов: com.ibm.icu.util.TimeZone$SystemTimeZoneType.ordinal, com.ibm.icu.impl.ZoneMeta.getSystemZIDs, com.ibm.icu.impl.ZoneMeta.getCanonicalSystemZIDs, com.ibm.icu.impl.ZoneMeta.getCanonicalSystemLocationZIDs, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta$1.$SwitchMap$com$ibm$icu$util$TimeZone$SystemTimeZoneType, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized int countEquivalentIDs(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "links"
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.openOlsonResource, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getIntVector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static synchronized java.lang.String getEquivalentID(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "", "links"
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.openOlsonResource, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getIntVector, com.ibm.icu.impl.ZoneMeta.getZoneID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static synchronized java.lang.String[] getZoneIDs() {
        // Байткод инструкций: 25
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "zoneinfo64", "Names"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.getStringArray
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.ZONEIDS, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getZoneID(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getZoneIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getZoneIndex(java.lang.String arg0) {
        // Байткод инструкций: 53
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getZoneIDs, java.lang.String.compareTo и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getCanonicalCLDRID(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.getCanonicalID, com.ibm.icu.util.TimeZone.getID, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCanonicalCLDRID(java.lang.String arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "zoneinfo64", "Zones"
        // Вызовы методов: com.ibm.icu.impl.ICUCache.get, com.ibm.icu.impl.ZoneMeta.findCLDRCanonicalID, com.ibm.icu.impl.ZoneMeta.getZoneIndex, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get и другие...
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.CANONICAL_ID_CACHE, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String findCLDRCanonicalID(java.lang.String arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "keyTypeData", "typeMap" и еще 3
        // Вызовы методов: java.lang.String.replace, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getString и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getRegion(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "zoneinfo64", "Regions"
        // Вызовы методов: com.ibm.icu.impl.ICUCache.get, com.ibm.icu.impl.ZoneMeta.getZoneIndex, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getSize
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.REGION_CACHE, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCanonicalCountry(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "001"
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getRegion, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCanonicalCountry(java.lang.String arg0, com.ibm.icu.util.Output arg1) {
        // Байткод инструкций: 102
        // Строковые константы: "001", "com/ibm/icu/impl/data/icudt66b", "metaZones" и еще 1
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getRegion, java.lang.String.equals, com.ibm.icu.impl.ICUCache.get, com.ibm.icu.util.TimeZone.getAvailableIDs, java.util.Set.size и другие...
        // Доступ к полям: java.lang.Boolean.FALSE, com.ibm.icu.util.Output.value, com.ibm.icu.impl.ZoneMeta.SINGLE_COUNTRY_CACHE, com.ibm.icu.util.TimeZone$SystemTimeZoneType.CANONICAL_LOCATION, com.ibm.icu.impl.ZoneMeta.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.UResourceBundle openOlsonResource(com.ibm.icu.util.UResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "zoneinfo64", "Zones"
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getZoneIndex, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getType, com.ibm.icu.util.UResourceBundle.getInt
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.OlsonTimeZone getSystemTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta$SystemTimeZoneCache.getInstance
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.SYSTEM_ZONE_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.SimpleTimeZone getCustomTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.parseCustomID, java.lang.Integer.valueOf, com.ibm.icu.impl.ZoneMeta$CustomTimeZoneCache.getInstance
        // Доступ к полям: com.ibm.icu.impl.ZoneMeta.CUSTOM_ZONE_CACHE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCustomID(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.parseCustomID, com.ibm.icu.impl.ZoneMeta.formatCustomID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean parseCustomID(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 269
        // Строковые константы: "GMT", "GMT", "GMT"
        // Вызовы методов: java.lang.String.length, java.lang.String.toUpperCase, java.lang.String.startsWith, java.text.ParsePosition.<init>, java.text.ParsePosition.getIndex и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.util.SimpleTimeZone getCustomTimeZone(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.formatCustomID, com.ibm.icu.util.SimpleTimeZone.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String formatCustomID(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 73
        // Строковые константы: "GMT"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortID(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.getCanonicalID, com.ibm.icu.util.TimeZone.getID, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.impl.ZoneMeta.getShortIDFromCanonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getShortID(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.impl.ZoneMeta.getShortIDFromCanonical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getShortIDFromCanonical(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "keyTypeData", "typeMap" и еще 1
        // Вызовы методов: java.lang.String.replace, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getString
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
