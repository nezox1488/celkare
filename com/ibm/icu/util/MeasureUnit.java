package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/MeasureUnit.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MeasureUnit implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1839973855554750484;
    private static final java.util.Map cache;
    private static boolean cacheIsPopulated;
    protected final java.lang.String type;
    protected final java.lang.String subType;
    static final com.ibm.icu.text.UnicodeSet ASCII;
    static final com.ibm.icu.text.UnicodeSet ASCII_HYPHEN_DIGITS;
    private static com.ibm.icu.util.MeasureUnit$Factory UNIT_FACTORY;
    static com.ibm.icu.util.MeasureUnit$Factory CURRENCY_FACTORY;
    static com.ibm.icu.util.MeasureUnit$Factory TIMEUNIT_FACTORY;
    static com.ibm.icu.util.MeasureUnit$Factory NOUNIT_FACTORY;
    public static final com.ibm.icu.util.MeasureUnit G_FORCE;
    public static final com.ibm.icu.util.MeasureUnit METER_PER_SECOND_SQUARED;
    public static final com.ibm.icu.util.MeasureUnit ARC_MINUTE;
    public static final com.ibm.icu.util.MeasureUnit ARC_SECOND;
    public static final com.ibm.icu.util.MeasureUnit DEGREE;
    public static final com.ibm.icu.util.MeasureUnit RADIAN;
    public static final com.ibm.icu.util.MeasureUnit REVOLUTION_ANGLE;
    public static final com.ibm.icu.util.MeasureUnit ACRE;
    public static final com.ibm.icu.util.MeasureUnit DUNAM;
    public static final com.ibm.icu.util.MeasureUnit HECTARE;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_CENTIMETER;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_FOOT;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_INCH;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_KILOMETER;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_METER;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_MILE;
    public static final com.ibm.icu.util.MeasureUnit SQUARE_YARD;
    public static final com.ibm.icu.util.MeasureUnit KARAT;
    public static final com.ibm.icu.util.MeasureUnit MILLIGRAM_PER_DECILITER;
    public static final com.ibm.icu.util.MeasureUnit MILLIMOLE_PER_LITER;
    public static final com.ibm.icu.util.MeasureUnit MOLE;
    public static final com.ibm.icu.util.MeasureUnit PART_PER_MILLION;
    public static final com.ibm.icu.util.MeasureUnit PERCENT;
    public static final com.ibm.icu.util.MeasureUnit PERMILLE;
    public static final com.ibm.icu.util.MeasureUnit PERMYRIAD;
    public static final com.ibm.icu.util.MeasureUnit LITER_PER_100KILOMETERS;
    public static final com.ibm.icu.util.MeasureUnit LITER_PER_KILOMETER;
    public static final com.ibm.icu.util.MeasureUnit MILE_PER_GALLON;
    public static final com.ibm.icu.util.MeasureUnit MILE_PER_GALLON_IMPERIAL;
    public static final com.ibm.icu.util.MeasureUnit BIT;
    public static final com.ibm.icu.util.MeasureUnit BYTE;
    public static final com.ibm.icu.util.MeasureUnit GIGABIT;
    public static final com.ibm.icu.util.MeasureUnit GIGABYTE;
    public static final com.ibm.icu.util.MeasureUnit KILOBIT;
    public static final com.ibm.icu.util.MeasureUnit KILOBYTE;
    public static final com.ibm.icu.util.MeasureUnit MEGABIT;
    public static final com.ibm.icu.util.MeasureUnit MEGABYTE;
    public static final com.ibm.icu.util.MeasureUnit PETABYTE;
    public static final com.ibm.icu.util.MeasureUnit TERABIT;
    public static final com.ibm.icu.util.MeasureUnit TERABYTE;
    public static final com.ibm.icu.util.MeasureUnit CENTURY;
    public static final com.ibm.icu.util.TimeUnit DAY;
    public static final com.ibm.icu.util.MeasureUnit DAY_PERSON;
    public static final com.ibm.icu.util.MeasureUnit DECADE;
    public static final com.ibm.icu.util.TimeUnit HOUR;
    public static final com.ibm.icu.util.MeasureUnit MICROSECOND;
    public static final com.ibm.icu.util.MeasureUnit MILLISECOND;
    public static final com.ibm.icu.util.TimeUnit MINUTE;
    public static final com.ibm.icu.util.TimeUnit MONTH;
    public static final com.ibm.icu.util.MeasureUnit MONTH_PERSON;
    public static final com.ibm.icu.util.MeasureUnit NANOSECOND;
    public static final com.ibm.icu.util.TimeUnit SECOND;
    public static final com.ibm.icu.util.TimeUnit WEEK;
    public static final com.ibm.icu.util.MeasureUnit WEEK_PERSON;
    public static final com.ibm.icu.util.TimeUnit YEAR;
    public static final com.ibm.icu.util.MeasureUnit YEAR_PERSON;
    public static final com.ibm.icu.util.MeasureUnit AMPERE;
    public static final com.ibm.icu.util.MeasureUnit MILLIAMPERE;
    public static final com.ibm.icu.util.MeasureUnit OHM;
    public static final com.ibm.icu.util.MeasureUnit VOLT;
    public static final com.ibm.icu.util.MeasureUnit BRITISH_THERMAL_UNIT;
    public static final com.ibm.icu.util.MeasureUnit CALORIE;
    public static final com.ibm.icu.util.MeasureUnit ELECTRONVOLT;
    public static final com.ibm.icu.util.MeasureUnit FOODCALORIE;
    public static final com.ibm.icu.util.MeasureUnit JOULE;
    public static final com.ibm.icu.util.MeasureUnit KILOCALORIE;
    public static final com.ibm.icu.util.MeasureUnit KILOJOULE;
    public static final com.ibm.icu.util.MeasureUnit KILOWATT_HOUR;
    public static final com.ibm.icu.util.MeasureUnit THERM_US;
    public static final com.ibm.icu.util.MeasureUnit NEWTON;
    public static final com.ibm.icu.util.MeasureUnit POUND_FORCE;
    public static final com.ibm.icu.util.MeasureUnit GIGAHERTZ;
    public static final com.ibm.icu.util.MeasureUnit HERTZ;
    public static final com.ibm.icu.util.MeasureUnit KILOHERTZ;
    public static final com.ibm.icu.util.MeasureUnit MEGAHERTZ;
    public static final com.ibm.icu.util.MeasureUnit DOT_PER_CENTIMETER;
    public static final com.ibm.icu.util.MeasureUnit DOT_PER_INCH;
    public static final com.ibm.icu.util.MeasureUnit EM;
    public static final com.ibm.icu.util.MeasureUnit MEGAPIXEL;
    public static final com.ibm.icu.util.MeasureUnit PIXEL;
    public static final com.ibm.icu.util.MeasureUnit PIXEL_PER_CENTIMETER;
    public static final com.ibm.icu.util.MeasureUnit PIXEL_PER_INCH;
    public static final com.ibm.icu.util.MeasureUnit ASTRONOMICAL_UNIT;
    public static final com.ibm.icu.util.MeasureUnit CENTIMETER;
    public static final com.ibm.icu.util.MeasureUnit DECIMETER;
    public static final com.ibm.icu.util.MeasureUnit FATHOM;
    public static final com.ibm.icu.util.MeasureUnit FOOT;
    public static final com.ibm.icu.util.MeasureUnit FURLONG;
    public static final com.ibm.icu.util.MeasureUnit INCH;
    public static final com.ibm.icu.util.MeasureUnit KILOMETER;
    public static final com.ibm.icu.util.MeasureUnit LIGHT_YEAR;
    public static final com.ibm.icu.util.MeasureUnit METER;
    public static final com.ibm.icu.util.MeasureUnit MICROMETER;
    public static final com.ibm.icu.util.MeasureUnit MILE;
    public static final com.ibm.icu.util.MeasureUnit MILE_SCANDINAVIAN;
    public static final com.ibm.icu.util.MeasureUnit MILLIMETER;
    public static final com.ibm.icu.util.MeasureUnit NANOMETER;
    public static final com.ibm.icu.util.MeasureUnit NAUTICAL_MILE;
    public static final com.ibm.icu.util.MeasureUnit PARSEC;
    public static final com.ibm.icu.util.MeasureUnit PICOMETER;
    public static final com.ibm.icu.util.MeasureUnit POINT;
    public static final com.ibm.icu.util.MeasureUnit SOLAR_RADIUS;
    public static final com.ibm.icu.util.MeasureUnit YARD;
    public static final com.ibm.icu.util.MeasureUnit LUX;
    public static final com.ibm.icu.util.MeasureUnit SOLAR_LUMINOSITY;
    public static final com.ibm.icu.util.MeasureUnit CARAT;
    public static final com.ibm.icu.util.MeasureUnit DALTON;
    public static final com.ibm.icu.util.MeasureUnit EARTH_MASS;
    public static final com.ibm.icu.util.MeasureUnit GRAM;
    public static final com.ibm.icu.util.MeasureUnit KILOGRAM;
    public static final com.ibm.icu.util.MeasureUnit METRIC_TON;
    public static final com.ibm.icu.util.MeasureUnit MICROGRAM;
    public static final com.ibm.icu.util.MeasureUnit MILLIGRAM;
    public static final com.ibm.icu.util.MeasureUnit OUNCE;
    public static final com.ibm.icu.util.MeasureUnit OUNCE_TROY;
    public static final com.ibm.icu.util.MeasureUnit POUND;
    public static final com.ibm.icu.util.MeasureUnit SOLAR_MASS;
    public static final com.ibm.icu.util.MeasureUnit STONE;
    public static final com.ibm.icu.util.MeasureUnit TON;
    public static final com.ibm.icu.util.MeasureUnit GIGAWATT;
    public static final com.ibm.icu.util.MeasureUnit HORSEPOWER;
    public static final com.ibm.icu.util.MeasureUnit KILOWATT;
    public static final com.ibm.icu.util.MeasureUnit MEGAWATT;
    public static final com.ibm.icu.util.MeasureUnit MILLIWATT;
    public static final com.ibm.icu.util.MeasureUnit WATT;
    public static final com.ibm.icu.util.MeasureUnit ATMOSPHERE;
    public static final com.ibm.icu.util.MeasureUnit BAR;
    public static final com.ibm.icu.util.MeasureUnit HECTOPASCAL;
    public static final com.ibm.icu.util.MeasureUnit INCH_HG;
    public static final com.ibm.icu.util.MeasureUnit KILOPASCAL;
    public static final com.ibm.icu.util.MeasureUnit MEGAPASCAL;
    public static final com.ibm.icu.util.MeasureUnit MILLIBAR;
    public static final com.ibm.icu.util.MeasureUnit MILLIMETER_OF_MERCURY;
    public static final com.ibm.icu.util.MeasureUnit PASCAL;
    public static final com.ibm.icu.util.MeasureUnit POUND_PER_SQUARE_INCH;
    public static final com.ibm.icu.util.MeasureUnit KILOMETER_PER_HOUR;
    public static final com.ibm.icu.util.MeasureUnit KNOT;
    public static final com.ibm.icu.util.MeasureUnit METER_PER_SECOND;
    public static final com.ibm.icu.util.MeasureUnit MILE_PER_HOUR;
    public static final com.ibm.icu.util.MeasureUnit CELSIUS;
    public static final com.ibm.icu.util.MeasureUnit FAHRENHEIT;
    public static final com.ibm.icu.util.MeasureUnit GENERIC_TEMPERATURE;
    public static final com.ibm.icu.util.MeasureUnit KELVIN;
    public static final com.ibm.icu.util.MeasureUnit NEWTON_METER;
    public static final com.ibm.icu.util.MeasureUnit POUND_FOOT;
    public static final com.ibm.icu.util.MeasureUnit ACRE_FOOT;
    public static final com.ibm.icu.util.MeasureUnit BARREL;
    public static final com.ibm.icu.util.MeasureUnit BUSHEL;
    public static final com.ibm.icu.util.MeasureUnit CENTILITER;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_CENTIMETER;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_FOOT;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_INCH;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_KILOMETER;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_METER;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_MILE;
    public static final com.ibm.icu.util.MeasureUnit CUBIC_YARD;
    public static final com.ibm.icu.util.MeasureUnit CUP;
    public static final com.ibm.icu.util.MeasureUnit CUP_METRIC;
    public static final com.ibm.icu.util.MeasureUnit DECILITER;
    public static final com.ibm.icu.util.MeasureUnit FLUID_OUNCE;
    public static final com.ibm.icu.util.MeasureUnit FLUID_OUNCE_IMPERIAL;
    public static final com.ibm.icu.util.MeasureUnit GALLON;
    public static final com.ibm.icu.util.MeasureUnit GALLON_IMPERIAL;
    public static final com.ibm.icu.util.MeasureUnit HECTOLITER;
    public static final com.ibm.icu.util.MeasureUnit LITER;
    public static final com.ibm.icu.util.MeasureUnit MEGALITER;
    public static final com.ibm.icu.util.MeasureUnit MILLILITER;
    public static final com.ibm.icu.util.MeasureUnit PINT;
    public static final com.ibm.icu.util.MeasureUnit PINT_METRIC;
    public static final com.ibm.icu.util.MeasureUnit QUART;
    public static final com.ibm.icu.util.MeasureUnit TABLESPOON;
    public static final com.ibm.icu.util.MeasureUnit TEASPOON;
    private static java.util.HashMap unitPerUnitToSingleUnit;

    // ========== МЕТОДЫ ==========

    protected MeasureUnit(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.type, com.ibm.icu.util.MeasureUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSubtype() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.type, com.ibm.icu.util.MeasureUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.type, com.ibm.icu.util.MeasureUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "-"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.type, com.ibm.icu.util.MeasureUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized java.util.Set getAvailableTypes() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.populateCache, java.util.Map.keySet, java.util.Collections.unmodifiableSet
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized java.util.Set getAvailable(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.util.MeasureUnit.populateCache, java.util.Map.get, java.util.Collections.emptySet, java.util.Map.values, com.ibm.icu.impl.CollectionSet.<init>
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized java.util.Set getAvailable() {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.HashSet.<init>, com.ibm.icu.util.MeasureUnit.getAvailableTypes, java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.MeasureUnit internalGetInstance(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "Type and subType must be non-n...", "currency", "The type or subType are invali..." и еще 3
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.String.equals, com.ibm.icu.text.UnicodeSet.containsAll, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.MeasureUnit.addUnit и другие...
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.ASCII, com.ibm.icu.util.MeasureUnit.ASCII_HYPHEN_DIGITS, com.ibm.icu.util.MeasureUnit.CURRENCY_FACTORY, com.ibm.icu.util.MeasureUnit.TIMEUNIT_FACTORY, com.ibm.icu.util.MeasureUnit.NOUNIT_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.MeasureUnit resolveUnitPerUnit(com.ibm.icu.util.MeasureUnit arg0, com.ibm.icu.util.MeasureUnit arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Pair.of, java.util.HashMap.get
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.unitPerUnitToSingleUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void populateCache() {
        // Байткод инструкций: 32
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b...", "en", "units" и еще 3
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, com.ibm.icu.util.MeasureUnit$MeasureUnitSink.<init>, com.ibm.icu.impl.ICUResourceBundle.getAllItemsWithFallback, com.ibm.icu.util.MeasureUnit$CurrencyNumericCodeSink.<init>
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.cacheIsPopulated, com.ibm.icu.impl.ICUResourceBundle.ICU_DATA_CLASS_LOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static synchronized com.ibm.icu.util.MeasureUnit addUnit(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.MeasureUnit$Factory arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.Map.get, java.util.HashMap.<init>, java.util.Map.put, java.util.Map.entrySet, java.util.Set.iterator
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.cache, com.ibm.icu.util.MeasureUnit.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.MeasureUnit$MeasureUnitProxy.<init>
        // Доступ к полям: com.ibm.icu.util.MeasureUnit.type, com.ibm.icu.util.MeasureUnit.subType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
