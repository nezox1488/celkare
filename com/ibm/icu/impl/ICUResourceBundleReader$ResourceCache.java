package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUResourceBundleReader$ResourceCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class ICUResourceBundleReader$ResourceCache {

    // ========== ПОЛЯ ==========
    private static final int SIMPLE_LENGTH = 32;
    private static final int ROOT_BITS = 7;
    private static final int NEXT_BITS = 6;
    private int[] keys;
    private java.lang.Object[] values;
    private int length;
    private int maxOffsetBits;
    private int levelBitsList;
    private com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache$Level rootLevel;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static boolean storeDirectly(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.CacheValue.futureInstancesWillBeStrong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final java.lang.Object putIfCleared(java.lang.Object[] arg0, int arg1, java.lang.Object arg2, int arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.ref.SoftReference.get, com.ibm.icu.impl.CacheValue.futureInstancesWillBeStrong, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ICUResourceBundleReader$ResourceCache(int arg0) {
        // Байткод инструкций: 113
        // Числовые константы: 134217727
        // Вызовы методов: java.lang.Object.<init>, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.keys, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.values, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.$assertionsDisabled, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.maxOffsetBits, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.levelBitsList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int makeKey(int arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.access$2200
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.maxOffsetBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findSimple(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.binarySearch
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.keys, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    synchronized java.lang.Object get(int arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.access$2200, java.lang.AssertionError.<init>, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.findSimple, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.makeKey, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache$Level.get и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.$assertionsDisabled, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.length, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.values, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.rootLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized java.lang.Object putIfAbsent(int arg0, java.lang.Object arg1, int arg2) {
        // Байткод инструкций: 136
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.findSimple, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.putIfCleared, java.lang.System.arraycopy, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.storeDirectly, java.lang.ref.SoftReference.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.length, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.values, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.keys, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.levelBitsList, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.rootLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$2000(java.lang.Object[] arg0, int arg1, java.lang.Object arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.putIfCleared
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$2100(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.storeDirectly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
