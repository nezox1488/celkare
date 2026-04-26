package org.apache.commons.compress.compressors.bzip2;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/bzip2/BlockSort.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class BlockSort {

    // ========== ПОЛЯ ==========
    private static final int QSORT_STACK_SIZE = 1000;
    private static final int FALLBACK_QSORT_STACK_SIZE = 100;
    private static final int STACK_SIZE = 1000;
    private int workDone;
    private int workLimit;
    private boolean firstAttempt;
    private final int[] stack_ll;
    private final int[] stack_hh;
    private final int[] stack_dd;
    private final int[] mainSort_runningOrder;
    private final int[] mainSort_copy;
    private final boolean[] mainSort_bigDone;
    private final int[] ftab;
    private final char[] quadrant;
    private static final int FALLBACK_QSORT_SMALL_THRESH = 10;
    private int[] eclass;
    private static final int[] INCS;
    private static final int SMALL_THRESH = 20;
    private static final int DEPTH_THRESH = 10;
    private static final int WORK_FACTOR = 30;
    private static final int SETMASK = 2097152;
    private static final int CLEARMASK = -2097153;

    // ========== МЕТОДЫ ==========

    BlockSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg0) {
        // Байткод инструкций: 35
        // Числовые константы: 65537
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.stack_ll, org.apache.commons.compress.compressors.bzip2.BlockSort.stack_hh, org.apache.commons.compress.compressors.bzip2.BlockSort.stack_dd, org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort_runningOrder, org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort_copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void blockSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg0, int arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.fallbackSort, org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.workLimit, org.apache.commons.compress.compressors.bzip2.BlockSort.workDone, org.apache.commons.compress.compressors.bzip2.BlockSort.firstAttempt, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.fmap, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.origPtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void fallbackSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg0, int arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.fallbackSort и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.block, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.fmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fallbackSimpleSort(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 113
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fswap(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fvswap(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.fswap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int fmin(int arg0, int arg1) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void fpush(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.stack_ll, org.apache.commons.compress.compressors.bzip2.BlockSort.stack_hh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] fpop(int arg0) {
        // Байткод инструкций: 17
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.stack_ll, org.apache.commons.compress.compressors.bzip2.BlockSort.stack_hh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fallbackQSort3(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 272
        // Числовые константы: 7621, 32768, 3
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.fpush, org.apache.commons.compress.compressors.bzip2.BlockSort.fpop, org.apache.commons.compress.compressors.bzip2.BlockSort.fallbackSimpleSort, org.apache.commons.compress.compressors.bzip2.BlockSort.fswap, org.apache.commons.compress.compressors.bzip2.BlockSort.fmin и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] getEclass() {
        // Байткод инструкций: 18
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.eclass, org.apache.commons.compress.compressors.bzip2.BlockSort.quadrant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void fallbackSort(int[] arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 266
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.getEclass, java.util.BitSet.<init>, java.util.BitSet.set, java.util.BitSet.clear, java.util.BitSet.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean mainSimpleSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 555
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.firstAttempt, org.apache.commons.compress.compressors.bzip2.BlockSort.workDone, org.apache.commons.compress.compressors.bzip2.BlockSort.workLimit, org.apache.commons.compress.compressors.bzip2.BlockSort.INCS, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.fmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void vswap(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 27
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte med3(byte arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 33
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void mainQSort3(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 340
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.mainSimpleSort, org.apache.commons.compress.compressors.bzip2.BlockSort.med3, org.apache.commons.compress.compressors.bzip2.BlockSort.vswap и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.stack_ll, org.apache.commons.compress.compressors.bzip2.BlockSort.stack_hh, org.apache.commons.compress.compressors.bzip2.BlockSort.stack_dd, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.fmap, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void mainSort(org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg0, int arg1) {
        // Байткод инструкций: 569
        // Числовые константы: 65537, 65536, 2097152, 2097152, -2097153 и еще 9
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.mainQSort3 и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort_runningOrder, org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort_copy, org.apache.commons.compress.compressors.bzip2.BlockSort.mainSort_bigDone, org.apache.commons.compress.compressors.bzip2.BlockSort.ftab, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
