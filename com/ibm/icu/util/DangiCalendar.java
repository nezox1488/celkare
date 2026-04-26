package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/DangiCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DangiCalendar extends com.ibm.icu.util.ChineseCalendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8156297445349501985;
    private static final int DANGI_EPOCH_YEAR = -2332;
    private static final com.ibm.icu.util.TimeZone KOREA_ZONE;

    // ========== МЕТОДЫ ==========

    public DangiCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.DangiCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DangiCalendar(java.util.Date arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.DangiCalendar.<init>, com.ibm.icu.util.DangiCalendar.setTime
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DangiCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.DangiCalendar.KOREA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "dangi"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
