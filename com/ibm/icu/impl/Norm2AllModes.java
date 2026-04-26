package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Norm2AllModes.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Norm2AllModes {

    // ========== ПОЛЯ ==========
    public final com.ibm.icu.impl.Normalizer2Impl impl;
    public final com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2 comp;
    public final com.ibm.icu.impl.Norm2AllModes$DecomposeNormalizer2 decomp;
    public final com.ibm.icu.impl.Norm2AllModes$FCDNormalizer2 fcd;
    public final com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2 fcc;
    private static com.ibm.icu.impl.CacheBase cache;
    public static final com.ibm.icu.impl.Norm2AllModes$NoopNormalizer2 NOOP_NORMALIZER2;

    // ========== МЕТОДЫ ==========

    private Norm2AllModes(com.ibm.icu.impl.Normalizer2Impl arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Norm2AllModes$ComposeNormalizer2.<init>, com.ibm.icu.impl.Norm2AllModes$DecomposeNormalizer2.<init>, com.ibm.icu.impl.Norm2AllModes$FCDNormalizer2.<init>
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.impl, com.ibm.icu.impl.Norm2AllModes.comp, com.ibm.icu.impl.Norm2AllModes.decomp, com.ibm.icu.impl.Norm2AllModes.fcd, com.ibm.icu.impl.Norm2AllModes.fcc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.impl.Norm2AllModes getInstanceFromSingleton(com.ibm.icu.impl.Norm2AllModes$Norm2AllModesSingleton arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes$Norm2AllModesSingleton.access$000, com.ibm.icu.impl.Norm2AllModes$Norm2AllModesSingleton.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.Norm2AllModes getNFCInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes$NFCSingleton.access$200, com.ibm.icu.impl.Norm2AllModes.getInstanceFromSingleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.Norm2AllModes getNFKCInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes$NFKCSingleton.access$300, com.ibm.icu.impl.Norm2AllModes.getInstanceFromSingleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.Norm2AllModes getNFKC_CFInstance() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes$NFKC_CFSingleton.access$400, com.ibm.icu.impl.Norm2AllModes.getInstanceFromSingleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.Norm2AllModes$Normalizer2WithImpl getN2WithImpl(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFCInstance, com.ibm.icu.impl.Norm2AllModes.getNFKCInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.decomp, com.ibm.icu.impl.Norm2AllModes.comp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.Norm2AllModes getInstance(java.nio.ByteBuffer arg0, java.lang.String arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "nfc", "nfkc", "nfkc_cf"
        // Вызовы методов: java.lang.String.equals, com.ibm.icu.impl.Norm2AllModes$NFCSingleton.access$200, com.ibm.icu.impl.Norm2AllModes$NFKCSingleton.access$300, com.ibm.icu.impl.Norm2AllModes$NFKC_CFSingleton.access$400, com.ibm.icu.impl.Norm2AllModes$Norm2AllModesSingleton.access$000
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.Normalizer2 getFCDNormalizer2() {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.getNFCInstance
        // Доступ к полям: com.ibm.icu.impl.Norm2AllModes.fcd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Norm2AllModes(com.ibm.icu.impl.Normalizer2Impl arg0, com.ibm.icu.impl.Norm2AllModes$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.Norm2AllModes.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
