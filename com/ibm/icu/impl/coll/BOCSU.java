package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/BOCSU.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BOCSU {

    // ========== ПОЛЯ ==========
    private static final int SLOPE_MIN_ = 3;
    private static final int SLOPE_MAX_ = 255;
    private static final int SLOPE_MIDDLE_ = 129;
    private static final int SLOPE_TAIL_COUNT_ = 253;
    private static final int SLOPE_MAX_BYTES_ = 4;
    private static final int SLOPE_SINGLE_ = 80;
    private static final int SLOPE_LEAD_2_ = 42;
    private static final int SLOPE_LEAD_3_ = 3;
    private static final int SLOPE_REACH_POS_1_ = 80;
    private static final int SLOPE_REACH_NEG_1_ = -80;
    private static final int SLOPE_REACH_POS_2_ = 10667;
    private static final int SLOPE_REACH_NEG_2_ = -10668;
    private static final int SLOPE_REACH_POS_3_ = 192785;
    private static final int SLOPE_REACH_NEG_3_ = -192786;
    private static final int SLOPE_START_POS_2_ = 210;
    private static final int SLOPE_START_POS_3_ = 252;
    private static final int SLOPE_START_NEG_2_ = 49;
    private static final int SLOPE_START_NEG_3_ = 7;

    // ========== МЕТОДЫ ==========

    public static int writeIdenticalLevelRun(int arg0, java.lang.CharSequence arg1, int arg2, int arg3, com.ibm.icu.util.ByteArrayWrapper arg4) {
        // Байткод инструкций: 89
        // Числовые константы: 40960, 65534
        // Вызовы методов: java.lang.CharSequence.length, com.ibm.icu.impl.coll.BOCSU.ensureAppendCapacity, java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.impl.coll.BOCSU.writeDiff и другие...
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.bytes, com.ibm.icu.util.ByteArrayWrapper.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void ensureAppendCapacity(com.ibm.icu.util.ByteArrayWrapper arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.ByteArrayWrapper.ensureCapacity
        // Доступ к полям: com.ibm.icu.util.ByteArrayWrapper.bytes, com.ibm.icu.util.ByteArrayWrapper.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private BOCSU() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final long getNegDivMod(int arg0, int arg1) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static final int writeDiff(int arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 270
        // Числовые константы: 192785, -192786
        // Вызовы методов: com.ibm.icu.impl.coll.BOCSU.getNegDivMod и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
