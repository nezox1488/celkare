package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/OlsonTimeZone.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class OlsonTimeZone extends com.ibm.icu.util.BasicTimeZone {

    // ========== ПОЛЯ ==========
    static final long serialVersionUID = -6281977362477515376;
    private static final int MAX_OFFSET_SECONDS = 86400;
    private int transitionCount;
    private int typeCount;
    private long[] transitionTimes64;
    private int[] typeOffsets;
    private byte[] typeMapData;
    private int finalStartYear;
    private double finalStartMillis;
    private com.ibm.icu.util.SimpleTimeZone finalZone;
    private volatile java.lang.String canonicalID;
    private static final java.lang.String ZONEINFORES = "zoneinfo64";
    private static final boolean DEBUG;
    private static final int SECONDS_PER_DAY = 86400;
    private transient com.ibm.icu.util.InitialTimeZoneRule initialRule;
    private transient com.ibm.icu.util.TimeZoneTransition firstTZTransition;
    private transient int firstTZTransitionIdx;
    private transient com.ibm.icu.util.TimeZoneTransition firstFinalTZTransition;
    private transient com.ibm.icu.util.TimeArrayTimeZoneRule[] historicRules;
    private transient com.ibm.icu.util.SimpleTimeZone finalZoneWithStartYear;
    private transient boolean transitionRulesInitialized;
    private static final int currentSerialVersion = 1;
    private int serialVersionOnStream;
    private volatile transient boolean isFrozen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 31
        // Строковые константы: "Month is not in the legal rang..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Grego.monthLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOffset(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 92
        // Числовые константы: 86400000, 86400000
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.SimpleTimeZone.getOffset, com.ibm.icu.impl.Grego.fieldsToDay, com.ibm.icu.impl.OlsonTimeZone.getHistoricalOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.finalStartYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRawOffset(int arg0) {
        // Байткод инструкций: 195
        // Строковые константы: "Attempt to modify a frozen Ols..."
        // Числовые константы: 86399999
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.OlsonTimeZone.getRawOffset, java.lang.System.currentTimeMillis, com.ibm.icu.impl.OlsonTimeZone.getID и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalStartMillis, com.ibm.icu.impl.OlsonTimeZone.finalStartYear, com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.isFrozen, com.ibm.icu.impl.OlsonTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getOffset(long arg0, boolean arg1, int[] arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.getOffset, com.ibm.icu.impl.OlsonTimeZone.getHistoricalOffset
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getOffsetFromLocal(long arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.getOffsetFromLocal, com.ibm.icu.impl.OlsonTimeZone.getHistoricalOffset
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRawOffset() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.impl.OlsonTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean useDaylightTime() {
        // Байткод инструкций: 101
        // Числовые константы: 86400, 86400
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.SimpleTimeZone.useDaylightTime, com.ibm.icu.impl.Grego.timeToFields, com.ibm.icu.impl.Grego.fieldsToDay, com.ibm.icu.impl.OlsonTimeZone.dstOffsetAt и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis, com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean observesDaylightTime() {
        // Байткод инструкций: 62
        // Числовые константы: 1000
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.util.SimpleTimeZone.useDaylightTime, com.ibm.icu.impl.Grego.floorDivide, com.ibm.icu.impl.OlsonTimeZone.dstOffsetAt и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis, com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getDSTSavings() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.SimpleTimeZone.getDSTSavings, com.ibm.icu.util.BasicTimeZone.getDSTSavings
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean inDaylightTime(java.util.Date arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Date.getTime, com.ibm.icu.impl.OlsonTimeZone.getOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasSameRules(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.hasSameRules, com.ibm.icu.util.SimpleTimeZone.hasSameRules, java.util.Arrays.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.finalStartYear, com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64, com.ibm.icu.impl.OlsonTimeZone.typeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getCanonicalID() {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.getID, com.ibm.icu.impl.OlsonTimeZone.getCanonicalID, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.canonicalID, com.ibm.icu.impl.OlsonTimeZone.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void constructEmpty() {
        // Байткод инструкций: 37
        // Числовые константы: 2147483647, 1.7976931348623157E308
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64, com.ibm.icu.impl.OlsonTimeZone.typeMapData, com.ibm.icu.impl.OlsonTimeZone.typeCount, com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OlsonTimeZone(com.ibm.icu.util.UResourceBundle arg0, com.ibm.icu.util.UResourceBundle arg1, java.lang.String arg2) {
        // Байткод инструкций: 27
        // Числовые константы: 2147483647, 1.7976931348623157E308
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>, com.ibm.icu.impl.OlsonTimeZone.construct
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalStartYear, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis, com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.canonicalID, com.ibm.icu.impl.OlsonTimeZone.serialVersionOnStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void construct(com.ibm.icu.util.UResourceBundle arg0, com.ibm.icu.util.UResourceBundle arg1, java.lang.String arg2) {
        // Байткод инструкций: 428
        // Строковые константы: "OlsonTimeZone(", ")", "transPre32" и еще 13
        // Числовые константы: 4294967295, 4294967295, 4294967295, 4294967295, 2147483647 и еще 2
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.util.UResourceBundle.getKey, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.DEBUG, java.lang.System.out, com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64, com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OlsonTimeZone(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "zoneinfo64"
        // Числовые константы: 2147483647, 1.7976931348623157E308
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ZoneMeta.openOlsonResource, com.ibm.icu.impl.OlsonTimeZone.construct
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalStartYear, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis, com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.canonicalID, com.ibm.icu.impl.OlsonTimeZone.serialVersionOnStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setID(java.lang.String arg0) {
        // Байткод инструкций: 50
        // Строковые константы: "Attempt to modify a frozen Ols..."
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.isFrozen, java.lang.UnsupportedOperationException.<init>, com.ibm.icu.impl.OlsonTimeZone.getID, com.ibm.icu.impl.OlsonTimeZone.getCanonicalID, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.canonicalID, com.ibm.icu.impl.OlsonTimeZone.$assertionsDisabled, com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getHistoricalOffset(long arg0, boolean arg1, int arg2, int arg3, int[] arg4) {
        // Байткод инструкций: 282
        // Числовые константы: 1000, 86400
        // Вызовы методов: com.ibm.icu.impl.Grego.floorDivide, com.ibm.icu.impl.OlsonTimeZone.initialRawOffset, com.ibm.icu.impl.OlsonTimeZone.initialDstOffset, com.ibm.icu.impl.OlsonTimeZone.zoneOffsetAt, com.ibm.icu.impl.OlsonTimeZone.dstOffsetAt и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getInt(byte arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int zoneOffsetAt(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.getInt
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.typeMapData, com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int rawOffsetAt(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.getInt
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.typeMapData, com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int dstOffsetAt(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.getInt
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.typeMapData, com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int initialRawOffset() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int initialDstOffset() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.typeOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 220
        // Строковые константы: "transitionCount=", ",typeCount=", ",transitionTimes=" и еще 8
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Long.toString и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.typeCount, com.ibm.icu.impl.OlsonTimeZone.transitionTimes64, com.ibm.icu.impl.OlsonTimeZone.typeOffsets, com.ibm.icu.impl.OlsonTimeZone.typeMapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.util.UResourceBundle loadRule(com.ibm.icu.util.UResourceBundle arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Rules"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.equals, com.ibm.icu.impl.Utility.arrayEquals, com.ibm.icu.util.SimpleTimeZone.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.typeMapData, com.ibm.icu.impl.OlsonTimeZone.finalStartYear, com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.typeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 127
        // Вызовы методов: java.lang.Double.doubleToLongBits, com.ibm.icu.util.SimpleTimeZone.hashCode, com.ibm.icu.util.BasicTimeZone.hashCode и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalStartYear, com.ibm.icu.impl.OlsonTimeZone.transitionCount, com.ibm.icu.impl.OlsonTimeZone.typeCount, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis, com.ibm.icu.impl.OlsonTimeZone.finalZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.util.TimeZoneTransition getNextTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 153
        // Числовые константы: 1000, 1000
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.initTransitionRules, com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.SimpleTimeZone.useDaylightTime, com.ibm.icu.util.SimpleTimeZone.getNextTransition, com.ibm.icu.impl.OlsonTimeZone.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.firstFinalTZTransition, com.ibm.icu.impl.OlsonTimeZone.finalZoneWithStartYear, com.ibm.icu.impl.OlsonTimeZone.historicRules, com.ibm.icu.impl.OlsonTimeZone.transitionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneTransition getPreviousTransition(long arg0, boolean arg1) {
        // Байткод инструкций: 149
        // Числовые константы: 1000, 1000
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.initTransitionRules, com.ibm.icu.util.TimeZoneTransition.getTime, com.ibm.icu.util.SimpleTimeZone.useDaylightTime, com.ibm.icu.util.SimpleTimeZone.getPreviousTransition, com.ibm.icu.impl.OlsonTimeZone.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.firstFinalTZTransition, com.ibm.icu.impl.OlsonTimeZone.finalZoneWithStartYear, com.ibm.icu.impl.OlsonTimeZone.historicRules, com.ibm.icu.impl.OlsonTimeZone.transitionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZoneRule[] getTimeZoneRules() {
        // Байткод инструкций: 135
        // Строковые константы: "(STD)"
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.initTransitionRules, com.ibm.icu.util.SimpleTimeZone.useDaylightTime, com.ibm.icu.util.SimpleTimeZone.getTimeZoneRules, java.lang.StringBuilder.<init>, com.ibm.icu.impl.OlsonTimeZone.getID и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.historicRules, com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.initialRule, com.ibm.icu.impl.OlsonTimeZone.finalZoneWithStartYear, com.ibm.icu.impl.OlsonTimeZone.finalStartMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void initTransitionRules() {
        // Байткод инструкций: 338
        // Строковые константы: "(STD)", "(DST)"
        // Числовые константы: 1000, 1000
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.OlsonTimeZone.getID, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.OlsonTimeZone.initialRawOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.transitionRulesInitialized, com.ibm.icu.impl.OlsonTimeZone.initialRule, com.ibm.icu.impl.OlsonTimeZone.firstTZTransition, com.ibm.icu.impl.OlsonTimeZone.firstFinalTZTransition, com.ibm.icu.impl.OlsonTimeZone.historicRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 44
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "zoneinfo64"
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.impl.OlsonTimeZone.getID, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.impl.ZoneMeta.openOlsonResource, com.ibm.icu.impl.OlsonTimeZone.construct
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.serialVersionOnStream, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER, com.ibm.icu.impl.OlsonTimeZone.transitionRulesInitialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.util.TimeZone freeze() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.TimeZone cloneAsThawed() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.util.BasicTimeZone.cloneAsThawed, com.ibm.icu.util.SimpleTimeZone.clone
        // Доступ к полям: com.ibm.icu.impl.OlsonTimeZone.finalZone, com.ibm.icu.impl.OlsonTimeZone.isFrozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object cloneAsThawed() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.cloneAsThawed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object freeze() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.OlsonTimeZone.freeze
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
