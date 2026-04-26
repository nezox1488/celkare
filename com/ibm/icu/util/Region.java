package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Region.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Region implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private java.lang.String field4;
    private int code;
    private com.ibm.icu.util.Region$RegionType type;
    private com.ibm.icu.util.Region containingRegion;
    private java.util.Set containedRegions;
    private java.util.List preferredValues;
    private static boolean regionDataIsLoaded;
    private static java.util.Map regionIDMap;
    private static java.util.Map numericCodeMap;
    private static java.util.Map regionAliases;
    private static java.util.ArrayList regions;
    private static java.util.ArrayList availableRegions;
    private static final java.lang.String UNKNOWN_REGION_ID = "ZZ";
    private static final java.lang.String OUTLYING_OCEANIA_REGION_ID = "QO";
    private static final java.lang.String WORLD_ID = "001";

    // ========== МЕТОДЫ ==========

    private Region() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.TreeSet.<init>
        // Доступ к полям: com.ibm.icu.util.Region.containingRegion, com.ibm.icu.util.Region.containedRegions, com.ibm.icu.util.Region.preferredValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized void loadRegionData() {
        // Байткод инструкций: 661
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "metadata", "alias" и еще 26
        // Вызовы методов: java.util.HashMap.<init>, com.ibm.icu.util.Region$RegionType.values, java.util.ArrayList.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.UResourceBundle.get и другие...
        // Доступ к полям: com.ibm.icu.util.Region.regionDataIsLoaded, com.ibm.icu.util.Region.regionAliases, com.ibm.icu.util.Region.regionIDMap, com.ibm.icu.util.Region.numericCodeMap, com.ibm.icu.util.Region.availableRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.Region getInstance(java.lang.String arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Unknown region id: "
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.util.Region.loadRegionData, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.util.Region.regionIDMap, com.ibm.icu.util.Region.regionAliases, com.ibm.icu.util.Region.type, com.ibm.icu.util.Region$RegionType.DEPRECATED, com.ibm.icu.util.Region.preferredValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Region getInstance(int arg0) {
        // Байткод инструкций: 73
        // Строковые константы: "", "00", "0" и еще 1
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, java.lang.Integer.valueOf, java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.util.Region.numericCodeMap, com.ibm.icu.util.Region.regionAliases, com.ibm.icu.util.Region.type, com.ibm.icu.util.Region$RegionType.DEPRECATED, com.ibm.icu.util.Region.preferredValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set getAvailable(com.ibm.icu.util.Region$RegionType arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, com.ibm.icu.util.Region$RegionType.ordinal, java.util.ArrayList.get, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.util.Region.availableRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Region getContainingRegion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData
        // Доступ к полям: com.ibm.icu.util.Region.containingRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.Region getContainingRegion(com.ibm.icu.util.Region$RegionType arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, com.ibm.icu.util.Region$RegionType.equals, com.ibm.icu.util.Region.getContainingRegion
        // Доступ к полям: com.ibm.icu.util.Region.containingRegion, com.ibm.icu.util.Region.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getContainedRegions() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.util.Region.containedRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getContainedRegions(com.ibm.icu.util.Region$RegionType arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, java.util.TreeSet.<init>, com.ibm.icu.util.Region.getContainedRegions, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getPreferredValues() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, java.util.Collections.unmodifiableList
        // Доступ к полям: com.ibm.icu.util.Region.type, com.ibm.icu.util.Region$RegionType.DEPRECATED, com.ibm.icu.util.Region.preferredValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(com.ibm.icu.util.Region arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.util.Region.loadRegionData, java.util.Set.contains, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.util.Region.containedRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Region.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumericCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Region.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.util.Region$RegionType getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Region.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.util.Region arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.compareTo
        // Доступ к полям: com.ibm.icu.util.Region.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.Region.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
