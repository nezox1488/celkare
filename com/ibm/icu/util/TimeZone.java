package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/TimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class TimeZone implements java.io.Serializable, java.lang.Cloneable, com.ibm.icu.util.Freezable {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger LOGGER;
    private static final long serialVersionUID = -744942128318337471;
    public static final int TIMEZONE_ICU = 0;
    public static final int TIMEZONE_JDK = 1;
    public static final int SHORT = 0;
    public static final int LONG = 1;
    public static final int SHORT_GENERIC = 2;
    public static final int LONG_GENERIC = 3;
    public static final int SHORT_GMT = 4;
    public static final int LONG_GMT = 5;
    public static final int SHORT_COMMONLY_USED = 6;
    public static final int GENERIC_LOCATION = 7;
    public static final java.lang.String UNKNOWN_ZONE_ID = "Etc/Unknown";
    static final java.lang.String GMT_ZONE_ID = "Etc/GMT";
    public static final com.ibm.icu.util.TimeZone UNKNOWN_ZONE;
    public static final com.ibm.icu.util.TimeZone GMT_ZONE;
    private java.lang.String ID;
    private static volatile com.ibm.icu.util.TimeZone defaultZone;
    private static int TZ_IMPL;
    private static final java.lang.String TZIMPL_CONFIG_KEY = "com.ibm.icu.util.TimeZone.DefaultTimeZoneType";
    private static final java.lang.String TZIMPL_CONFIG_ICU = "ICU";
    private static final java.lang.String TZIMPL_CONFIG_JDK = "JDK";
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public TimeZone() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected TimeZone(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: com.ibm.icu.util.TimeZone.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5);

    public int getOffset(long arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.TimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void getOffset(long arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.util.TimeZone.getRawOffset, com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.util.TimeZone.getOffset и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void setRawOffset(int arg0);

    public abstract int getRawOffset();

    public java.lang.String getID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZone.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setID(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Attempt to modify a frozen Tim..."
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.util.TimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.util.TimeZone.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getDisplayName() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.TimeZone._getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getDisplayName(java.util.Locale arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.TimeZone._getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone._getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getDisplayName(boolean arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.TimeZone.getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(boolean arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.TimeZone.getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(boolean arg0, int arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "Illegal style: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.TimeZone._getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String _getDisplayName(int arg0, boolean arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 244
        // Строковые константы: "locale is null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.text.TimeZoneFormat.getInstance, java.lang.System.currentTimeMillis, com.ibm.icu.util.Output.<init>, com.ibm.icu.text.TimeZoneFormat.format и другие...
        // Доступ к полям: com.ibm.icu.text.TimeZoneFormat$TimeType.UNKNOWN, com.ibm.icu.text.TimeZoneFormat$Style.GENERIC_LOCATION, com.ibm.icu.text.TimeZoneFormat$Style.GENERIC_LONG, com.ibm.icu.text.TimeZoneFormat$Style.GENERIC_SHORT, com.ibm.icu.util.Output.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDSTSavings() {
        // Байткод инструкций: 8
        // Числовые константы: 3600000
        // Вызовы методов: com.ibm.icu.util.TimeZone.useDaylightTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract boolean useDaylightTime();

    public boolean observesDaylightTime() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.TimeZone.useDaylightTime, java.util.Date.<init>, com.ibm.icu.util.TimeZone.inDaylightTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean inDaylightTime(java.util.Date arg0);

    public static com.ibm.icu.util.TimeZone getTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getTimeZone
        // Доступ к полям: com.ibm.icu.util.TimeZone.TZ_IMPL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.TimeZone getFrozenTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getTimeZone
        // Доступ к полям: com.ibm.icu.util.TimeZone.TZ_IMPL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.TimeZone getTimeZone(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.TimeZone getTimeZone(java.lang.String arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 55
        // Строковые константы: """, "" is a bogus id so timezone is..."
        // Вызовы методов: com.ibm.icu.impl.JavaTimeZone.createTimeZone, com.ibm.icu.util.TimeZone.freeze, com.ibm.icu.util.TimeZone.getFrozenICUTimeZone, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.util.TimeZone.LOGGER, com.ibm.icu.util.TimeZone.UNKNOWN_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.util.BasicTimeZone getFrozenICUTimeZone(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getSystemTimeZone, com.ibm.icu.impl.ZoneMeta.getCustomTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void setDefaultTimeZoneType(int arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Invalid timezone type"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.util.TimeZone.TZ_IMPL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int getDefaultTimeZoneType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.TimeZone.TZ_IMPL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.util.Set getAvailableIDs(com.ibm.icu.util.TimeZone$SystemTimeZoneType arg0, java.lang.String arg1, java.lang.Integer arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getAvailableIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAvailableIDs(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Integer.valueOf, com.ibm.icu.util.TimeZone.getAvailableIDs, java.util.Set.toArray
        // Доступ к полям: com.ibm.icu.util.TimeZone$SystemTimeZoneType.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAvailableIDs(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.TimeZone.getAvailableIDs, java.util.Set.toArray
        // Доступ к полям: com.ibm.icu.util.TimeZone$SystemTimeZoneType.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAvailableIDs() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.TimeZone.getAvailableIDs, java.util.Set.toArray
        // Доступ к полям: com.ibm.icu.util.TimeZone$SystemTimeZoneType.ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int countEquivalentIDs(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.countEquivalentIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getEquivalentID(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ZoneMeta.getEquivalentID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.TimeZone getDefault() {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.impl.JavaTimeZone.<init>, java.util.TimeZone.getDefault, java.util.TimeZone.getID, com.ibm.icu.util.TimeZone.getFrozenTimeZone, com.ibm.icu.util.TimeZone.cloneAsThawed и другие...
        // Доступ к полям: com.ibm.icu.util.TimeZone.defaultZone, com.ibm.icu.util.TimeZone.TZ_IMPL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void setDefault(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.util.TimeZone.setICUDefault, com.ibm.icu.impl.JavaTimeZone.unwrap, com.ibm.icu.util.TimeZone.getID, java.util.TimeZone.getTimeZone, java.util.TimeZone.getID и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized void setICUDefault(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.util.TimeZone.isFrozen, com.ibm.icu.util.TimeZone.clone, com.ibm.icu.util.TimeZone.freeze
        // Доступ к полям: com.ibm.icu.util.TimeZone.defaultZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasSameRules(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.TimeZone.getRawOffset, com.ibm.icu.util.TimeZone.useDaylightTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.TimeZone.isFrozen, com.ibm.icu.util.TimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.util.TimeZone.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.util.TimeZone.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String getTZDataVersion() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getTZDataVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCanonicalID(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.TimeZone.getCanonicalID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getCanonicalID(java.lang.String arg0, boolean[] arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Etc/Unknown", "Etc/Unknown"
        // Вызовы методов: java.lang.String.length, java.lang.String.equals, com.ibm.icu.impl.ZoneMeta.getCanonicalCLDRID, com.ibm.icu.impl.ZoneMeta.getCustomID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getRegion(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Etc/Unknown", "Unknown system zone id: "
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.ZoneMeta.getRegion, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getWindowsID(java.lang.String arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "windowsZones", "mapTimezones" и еще 1
        // Вызовы методов: com.ibm.icu.util.TimeZone.getCanonicalID, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getIterator, com.ibm.icu.util.UResourceBundleIterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getIDForWindowsID(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "windowsZones", "mapTimezones" и еще 1
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get, com.ibm.icu.util.UResourceBundle.getString, java.lang.String.indexOf, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFrozen() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 5
        // Строковые константы: "Needs to be implemented by the..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.TimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.TimeZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
