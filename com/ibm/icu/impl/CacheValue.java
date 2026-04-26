package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CacheValue.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CacheValue {

    // ========== ПОЛЯ ==========
    private static volatile com.ibm.icu.impl.CacheValue$Strength strength;
    private static final com.ibm.icu.impl.CacheValue NULL_VALUE;

    // ========== МЕТОДЫ ==========

    public CacheValue() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setStrength(com.ibm.icu.impl.CacheValue$Strength arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.CacheValue.strength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean futureInstancesWillBeStrong() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.CacheValue.strength, com.ibm.icu.impl.CacheValue$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.ibm.icu.impl.CacheValue getInstance(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.CacheValue$StrongValue.<init>, com.ibm.icu.impl.CacheValue$SoftValue.<init>
        // Доступ к полям: com.ibm.icu.impl.CacheValue.NULL_VALUE, com.ibm.icu.impl.CacheValue.strength, com.ibm.icu.impl.CacheValue$Strength.STRONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNull() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.lang.Object get();

    public abstract java.lang.Object resetIfCleared(java.lang.Object arg0);

}
