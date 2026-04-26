package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/Bzip2DivSufSort.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class Bzip2DivSufSort {

    // ========== ПОЛЯ ==========
    private static final int STACK_SIZE = 64;
    private static final int BUCKET_A_SIZE = 256;
    private static final int BUCKET_B_SIZE = 65536;
    private static final int SS_BLOCKSIZE = 1024;
    private static final int INSERTIONSORT_THRESHOLD = 8;
    private static final int[] LOG_2_TABLE;
    private final int[] SA;
    private final byte[] field66;
    private final int n;

    // ========== МЕТОДЫ ==========

    Bzip2DivSufSort(byte[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.T, io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void swapElements(int[] arg0, int arg1, int[] arg2, int arg3) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int ssCompare(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 83
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int ssCompareLast(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 134
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ssInsertionSort(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompare и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ssFixdown(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 103
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ssHeapSort(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 134
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.swapElements, io.netty.handler.codec.compression.Bzip2DivSufSort.ssFixdown и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int ssMedian3(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 78
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int ssMedian5(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 172
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int ssPivot(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 102
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssMedian3, io.netty.handler.codec.compression.Bzip2DivSufSort.ssMedian5 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int ssLog(int arg0) {
        // Байткод инструкций: 22
        // Числовые константы: 65280
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.LOG_2_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int ssSubstringPartition(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 111
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ssMultiKeyIntroSort(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 844
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssLog, io.netty.handler.codec.compression.Bzip2DivSufSort.ssInsertionSort, io.netty.handler.codec.compression.Bzip2DivSufSort.ssHeapSort, io.netty.handler.codec.compression.Bzip2DivSufSort.ssSubstringPartition, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.a, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.b, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void ssBlockSwap(int[] arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.swapElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ssMergeForward(int arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 225
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssBlockSwap, io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompare и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ssMergeBackward(int arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 470
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssBlockSwap, io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompare и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getIDX(int arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ssMergeCheckEqual(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.getIDX, io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompare
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ssMerge(int arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 398
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssMergeBackward, io.netty.handler.codec.compression.Bzip2DivSufSort.ssMergeCheckEqual, io.netty.handler.codec.compression.Bzip2DivSufSort.ssMergeForward, java.lang.Math.min, io.netty.handler.codec.compression.Bzip2DivSufSort.getIDX и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.a, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.b, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.c, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void subStringSort(int arg0, int arg1, int arg2, int[] arg3, int arg4, int arg5, int arg6, boolean arg7, int arg8) {
        // Байткод инструкций: 200
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.ssMultiKeyIntroSort, io.netty.handler.codec.compression.Bzip2DivSufSort.ssMerge, io.netty.handler.codec.compression.Bzip2DivSufSort.ssCompareLast и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int trGetC(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void trFixdown(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 85
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trHeapSort(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 124
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC, io.netty.handler.codec.compression.Bzip2DivSufSort.swapElements, io.netty.handler.codec.compression.Bzip2DivSufSort.trFixdown и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trInsertionSort(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 83
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int trLog(int arg0) {
        // Байткод инструкций: 50
        // Числовые константы: -65536, -16777216, 65280
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.LOG_2_TABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int trMedian3(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 60
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int trMedian5(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 144
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int trPivot(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 108
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trMedian3, io.netty.handler.codec.compression.Bzip2DivSufSort.trMedian5 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lsUpdateGroup(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 81
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lsIntroSort(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 574
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trLog, io.netty.handler.codec.compression.Bzip2DivSufSort.trInsertionSort, io.netty.handler.codec.compression.Bzip2DivSufSort.lsUpdateGroup, io.netty.handler.codec.compression.Bzip2DivSufSort.trHeapSort, io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.a, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.b, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lsSort(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 140
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.lsIntroSort и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.compression.Bzip2DivSufSort$PartitionResult trPartition(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 280
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trGetC, io.netty.handler.codec.compression.Bzip2DivSufSort.swapElements, io.netty.handler.codec.compression.Bzip2DivSufSort$PartitionResult.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void trCopy(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 106
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trIntroSort(int arg0, int arg1, int arg2, int arg3, int arg4, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget arg5, int arg6) {
        // Байткод инструкций: 1463
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trLog, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget.update, io.netty.handler.codec.compression.Bzip2DivSufSort.trPartition, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.<init>, io.netty.handler.codec.compression.Bzip2DivSufSort.trCopy и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort$PartitionResult.first, io.netty.handler.codec.compression.Bzip2DivSufSort$PartitionResult.last, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.a, io.netty.handler.codec.compression.Bzip2DivSufSort$StackEntry.b
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trSort(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 90
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.trLog, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget.<init>, io.netty.handler.codec.compression.Bzip2DivSufSort.trIntroSort, io.netty.handler.codec.compression.Bzip2DivSufSort.lsSort и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget.chance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int BUCKET_B(int arg0, int arg1) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int BUCKET_BSTAR(int arg0, int arg1) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int sortTypeBstar(int[] arg0, int[] arg1) {
        // Байткод инструкций: 790
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.BUCKET_BSTAR, io.netty.handler.codec.compression.Bzip2DivSufSort.BUCKET_B, io.netty.handler.codec.compression.Bzip2DivSufSort.subStringSort, io.netty.handler.codec.compression.Bzip2DivSufSort.trSort и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.T, io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int constructBWT(int[] arg0, int[] arg1) {
        // Байткод инструкций: 261
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.BUCKET_BSTAR, io.netty.handler.codec.compression.Bzip2DivSufSort.BUCKET_B и другие...
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.T, io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bwt() {
        // Байткод инструкций: 48
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.compression.Bzip2DivSufSort.sortTypeBstar, io.netty.handler.codec.compression.Bzip2DivSufSort.constructBWT
        // Доступ к полям: io.netty.handler.codec.compression.Bzip2DivSufSort.SA, io.netty.handler.codec.compression.Bzip2DivSufSort.T, io.netty.handler.codec.compression.Bzip2DivSufSort.n
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
