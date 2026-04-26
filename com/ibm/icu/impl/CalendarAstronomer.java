package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CalendarAstronomer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CalendarAstronomer {

    // ========== ПОЛЯ ==========
    public static final double SIDEREAL_DAY = 23.93446960027;
    public static final double SOLAR_DAY = 24.065709816;
    public static final double SYNODIC_MONTH = 29.530588853;
    public static final double SIDEREAL_MONTH = 27.32166;
    public static final double TROPICAL_YEAR = 365.242191;
    public static final double SIDEREAL_YEAR = 365.25636;
    public static final int SECOND_MS = 1000;
    public static final int MINUTE_MS = 60000;
    public static final int HOUR_MS = 3600000;
    public static final long DAY_MS = 86400000;
    public static final long JULIAN_EPOCH_MS = -210866760000000;
    static final long EPOCH_2000_MS = 946598400000;
    private static final double PI = 3.141592653589793;
    private static final double PI2 = 6.283185307179586;
    private static final double RAD_HOUR = 3.819718634205488;
    private static final double DEG_RAD = 0.017453292519943295;
    private static final double RAD_DEG = 57.29577951308232;
    static final double JD_EPOCH = 2447891.5;
    static final double SUN_ETA_G = 4.87650757829735;
    static final double SUN_OMEGA_G = 4.935239984568769;
    static final double SUN_E = 0.016713;
    public static final com.ibm.icu.impl.CalendarAstronomer$SolarLongitude VERNAL_EQUINOX;
    public static final com.ibm.icu.impl.CalendarAstronomer$SolarLongitude SUMMER_SOLSTICE;
    public static final com.ibm.icu.impl.CalendarAstronomer$SolarLongitude AUTUMN_EQUINOX;
    public static final com.ibm.icu.impl.CalendarAstronomer$SolarLongitude WINTER_SOLSTICE;
    static final double moonL0 = 5.556284436750021;
    static final double moonP0 = 0.6342598060246725;
    static final double moonN0 = 5.559050068029439;
    static final double moonI = 0.08980357792017056;
    static final double moonE = 0.0549;
    static final double moonA = 384401.0;
    static final double moonT0 = 0.009042550854582622;
    static final double moonPi = 0.016592845198710092;
    public static final com.ibm.icu.impl.CalendarAstronomer$MoonAge NEW_MOON;
    public static final com.ibm.icu.impl.CalendarAstronomer$MoonAge FIRST_QUARTER;
    public static final com.ibm.icu.impl.CalendarAstronomer$MoonAge FULL_MOON;
    public static final com.ibm.icu.impl.CalendarAstronomer$MoonAge LAST_QUARTER;
    private long time;
    private double fLongitude;
    private double fLatitude;
    private long fGmtOffset;
    private static final double INVALID = 4.9E-324;
    private transient double julianDay;
    private transient double julianCentury;
    private transient double sunLongitude;
    private transient double meanAnomalySun;
    private transient double moonLongitude;
    private transient double moonEclipLong;
    private transient double eclipObliquity;
    private transient double siderealT0;
    private transient double siderealTime;
    private transient com.ibm.icu.impl.CalendarAstronomer$Equatorial moonPosition;

    // ========== МЕТОДЫ ==========

    public CalendarAstronomer() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.System.currentTimeMillis, com.ibm.icu.impl.CalendarAstronomer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CalendarAstronomer(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Date.getTime, com.ibm.icu.impl.CalendarAstronomer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CalendarAstronomer(long arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 4.9E-324, 4.9E-324, 4.9E-324, 4.9E-324, 4.9E-324 и еще 4
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.fLongitude, com.ibm.icu.impl.CalendarAstronomer.fLatitude, com.ibm.icu.impl.CalendarAstronomer.fGmtOffset, com.ibm.icu.impl.CalendarAstronomer.julianDay, com.ibm.icu.impl.CalendarAstronomer.julianCentury
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CalendarAstronomer(double arg0, double arg1) {
        // Байткод инструкций: 26
        // Числовые константы: 0.017453292519943295, 0.017453292519943295, 24.0, 3600000.0, 6.283185307179586
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.<init>, com.ibm.icu.impl.CalendarAstronomer.normPI
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.fLongitude, com.ibm.icu.impl.CalendarAstronomer.fLatitude, com.ibm.icu.impl.CalendarAstronomer.fGmtOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTime(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.clearCache
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDate(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Date.getTime, com.ibm.icu.impl.CalendarAstronomer.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setJulianDay(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 8.64E7, -210866760000000
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.clearCache
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time, com.ibm.icu.impl.CalendarAstronomer.julianDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.Date getDate() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.<init>
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getJulianDay() {
        // Байткод инструкций: 18
        // Числовые константы: 4.9E-324, -210866760000000, 8.64E7
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.julianDay, com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getJulianCentury() {
        // Байткод инструкций: 17
        // Числовые константы: 4.9E-324, 2415020.0, 36525.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getJulianDay
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.julianCentury
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getGreenwichSidereal() {
        // Байткод инструкций: 27
        // Числовые константы: 4.9E-324, 3600000.0, 24.0, 1.002737909, 24.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.normalize, com.ibm.icu.impl.CalendarAstronomer.getSiderealOffset
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.siderealTime, com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getSiderealOffset() {
        // Байткод инструкций: 40
        // Числовые константы: 4.9E-324, 0.5, 0.5, 2451545.0, 36525.0 и еще 4
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getJulianDay, java.lang.Math.floor, com.ibm.icu.impl.CalendarAstronomer.normalize
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.siderealT0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getLocalSidereal() {
        // Байткод инструкций: 11
        // Числовые константы: 3600000.0, 24.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getGreenwichSidereal, com.ibm.icu.impl.CalendarAstronomer.normalize
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.fGmtOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private long lstToUT(double arg0) {
        // Байткод инструкций: 29
        // Числовые константы: 0.9972695663, 24.0, 86400000, 86400000, 3600000.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getSiderealOffset, com.ibm.icu.impl.CalendarAstronomer.normalize
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time, com.ibm.icu.impl.CalendarAstronomer.fGmtOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final com.ibm.icu.impl.CalendarAstronomer$Equatorial eclipticToEquatorial(com.ibm.icu.impl.CalendarAstronomer$Ecliptic arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.eclipticToEquatorial
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer$Ecliptic.longitude, com.ibm.icu.impl.CalendarAstronomer$Ecliptic.latitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.impl.CalendarAstronomer$Equatorial eclipticToEquatorial(double arg0, double arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.eclipticObliquity, java.lang.Math.sin, java.lang.Math.cos, java.lang.Math.tan, java.lang.Math.atan2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.impl.CalendarAstronomer$Equatorial eclipticToEquatorial(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.eclipticToEquatorial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.CalendarAstronomer$Horizon eclipticToHorizon(double arg0) {
        // Байткод инструкций: 67
        // Числовые константы: 3.141592653589793, 12.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.eclipticToEquatorial, com.ibm.icu.impl.CalendarAstronomer.getLocalSidereal, java.lang.Math.sin, java.lang.Math.cos, java.lang.Math.asin и другие...
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer$Equatorial.ascension, com.ibm.icu.impl.CalendarAstronomer$Equatorial.declination, com.ibm.icu.impl.CalendarAstronomer.fLatitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getSunLongitude() {
        // Байткод инструкций: 24
        // Числовые константы: 4.9E-324
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getJulianDay, com.ibm.icu.impl.CalendarAstronomer.getSunLongitude
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.sunLongitude, com.ibm.icu.impl.CalendarAstronomer.meanAnomalySun
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double[] getSunLongitude(double arg0) {
        // Байткод инструкций: 33
        // Числовые константы: 2447891.5, 0.017202791632524146, 4.87650757829735, 4.935239984568769, 0.016713 и еще 1
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.norm2PI, com.ibm.icu.impl.CalendarAstronomer.trueAnomaly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.CalendarAstronomer$Equatorial getSunPosition() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getSunLongitude, com.ibm.icu.impl.CalendarAstronomer.eclipticToEquatorial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getSunTime(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Числовые константы: 365.242191, 60000
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer$1.<init>, com.ibm.icu.impl.CalendarAstronomer.timeOfAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSunTime(com.ibm.icu.impl.CalendarAstronomer$SolarLongitude arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getSunTime
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer$SolarLongitude.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSunRiseSet(boolean arg0) {
        // Байткод инструкций: 47
        // Числовые константы: 86400000, 86400000, 43200000, -6, 6 и еще 4
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.setTime, com.ibm.icu.impl.CalendarAstronomer$2.<init>, com.ibm.icu.impl.CalendarAstronomer.riseOrSet
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time, com.ibm.icu.impl.CalendarAstronomer.fGmtOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.ibm.icu.impl.CalendarAstronomer$Equatorial getMoonPosition() {
        // Байткод инструкций: 151
        // Числовые константы: 2447891.5, 0.22997150421858628, 5.556284436750021, 0.001944368345221015, 0.6342598060246725 и еще 14
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getSunLongitude, com.ibm.icu.impl.CalendarAstronomer.getJulianDay, com.ibm.icu.impl.CalendarAstronomer.norm2PI, java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.moonPosition, com.ibm.icu.impl.CalendarAstronomer.meanAnomalySun, com.ibm.icu.impl.CalendarAstronomer.moonLongitude, com.ibm.icu.impl.CalendarAstronomer.moonEclipLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getMoonAge() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getMoonPosition, com.ibm.icu.impl.CalendarAstronomer.norm2PI
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.moonEclipLong, com.ibm.icu.impl.CalendarAstronomer.sunLongitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMoonPhase() {
        // Байткод инструкций: 8
        // Числовые константы: 0.5
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getMoonAge, java.lang.Math.cos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long getMoonTime(double arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Числовые константы: 29.530588853, 60000
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer$3.<init>, com.ibm.icu.impl.CalendarAstronomer.timeOfAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMoonTime(com.ibm.icu.impl.CalendarAstronomer$MoonAge arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getMoonTime
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer$MoonAge.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMoonRiseSet(boolean arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 0.009302604913129777, 0.009890199094634533, 60000
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer$4.<init>, com.ibm.icu.impl.CalendarAstronomer.riseOrSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long timeOfAngle(com.ibm.icu.impl.CalendarAstronomer$AngleFunc arg0, double arg1, double arg2, long arg3, boolean arg4) {
        // Байткод инструкций: 109
        // Числовые константы: -6.283185307179586, 8.64E7, 6.283185307179586, 8.64E7, 8.0
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer$AngleFunc.eval, com.ibm.icu.impl.CalendarAstronomer.norm2PI, com.ibm.icu.impl.CalendarAstronomer.setTime, com.ibm.icu.impl.CalendarAstronomer.normPI, java.lang.Math.abs и другие...
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long riseOrSet(com.ibm.icu.impl.CalendarAstronomer$CoordFunc arg0, boolean arg1, double arg2, double arg3, long arg4) {
        // Байткод инструкций: 108
        // Числовые константы: 9223372036854775807, 6.283185307179586, 24.0, 6.283185307179586, 2.0 и еще 3
        // Вызовы методов: java.lang.Math.tan, com.ibm.icu.impl.CalendarAstronomer$CoordFunc.eval, java.lang.Math.acos, com.ibm.icu.impl.CalendarAstronomer.lstToUT, com.ibm.icu.impl.CalendarAstronomer.setTime и другие...
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.fLatitude, com.ibm.icu.impl.CalendarAstronomer$Equatorial.declination, com.ibm.icu.impl.CalendarAstronomer$Equatorial.ascension, com.ibm.icu.impl.CalendarAstronomer.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final double normalize(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Math.floor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static final double norm2PI(double arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 6.283185307179586
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static final double normPI(double arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 3.141592653589793, 6.283185307179586, 3.141592653589793
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double trueAnomaly(double arg0, double arg1) {
        // Байткод инструкций: 45
        // Числовые константы: 1.0E-5, 2.0, 2.0
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos, java.lang.Math.abs, java.lang.Math.tan, java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double eclipticObliquity() {
        // Байткод инструкций: 45
        // Числовые константы: 4.9E-324, 2451545.0, 2451545.0, 36525.0, 23.439292 и еще 4
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.getJulianDay
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.eclipObliquity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void clearCache() {
        // Байткод инструкций: 31
        // Числовые константы: 4.9E-324, 4.9E-324, 4.9E-324, 4.9E-324, 4.9E-324 и еще 4
        // Доступ к полям: com.ibm.icu.impl.CalendarAstronomer.julianDay, com.ibm.icu.impl.CalendarAstronomer.julianCentury, com.ibm.icu.impl.CalendarAstronomer.sunLongitude, com.ibm.icu.impl.CalendarAstronomer.meanAnomalySun, com.ibm.icu.impl.CalendarAstronomer.moonLongitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String local(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.TimeZone.getDefault, java.util.TimeZone.getRawOffset, java.util.Date.<init>, java.util.Date.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String radToHms(double arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "h", "m", "s"
        // Числовые константы: 3.819718634205488, 3.819718634205488, 60.0, 3.819718634205488, 60.0 и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Integer.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String radToDms(double arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "°", "'", """
        // Числовые константы: 57.29577951308232, 57.29577951308232, 60.0, 57.29577951308232, 60.0 и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Integer.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(double arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.radToHms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100(double arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.CalendarAstronomer.radToDms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
