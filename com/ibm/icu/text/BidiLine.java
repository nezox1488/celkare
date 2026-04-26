package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BidiLine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class BidiLine {

    // ========== МЕТОДЫ ==========

    BidiLine() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void setTrailingWSStart(com.ibm.icu.text.Bidi arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.text.Bidi.DirPropFlag и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.dirProps, com.ibm.icu.text.Bidi.levels, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.paraLevel, com.ibm.icu.text.Bidi.trailingWSStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.Bidi setLine(com.ibm.icu.text.Bidi arg0, int arg1, int arg2) {
        // Байткод инструкций: 251
        // Вызовы методов: com.ibm.icu.text.Bidi.<init>, java.lang.System.arraycopy, com.ibm.icu.text.Bidi.GetParaLevelAt, com.ibm.icu.text.Bidi.IsBidiControlChar, com.ibm.icu.text.Bidi.getDirPropsMemory и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.resultLength, com.ibm.icu.text.Bidi.originalLength, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.text, com.ibm.icu.text.Bidi.paraLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte getLevelAt(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.Bidi.GetParaLevelAt
        // Доступ к полям: com.ibm.icu.text.Bidi.direction, com.ibm.icu.text.Bidi.trailingWSStart, com.ibm.icu.text.Bidi.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] getLevels(com.ibm.icu.text.Bidi arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Arrays.fill, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.text.Bidi.trailingWSStart, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.levels, com.ibm.icu.text.Bidi.paraLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.BidiRun getLogicalRun(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.ibm.icu.text.BidiRun.<init>, com.ibm.icu.text.BidiLine.getRuns и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.BidiRun.start, com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.BidiRun getVisualRun(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.text.BidiRun.<init>
        // Доступ к полям: com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.BidiRun.start, com.ibm.icu.text.BidiRun.level, com.ibm.icu.text.BidiRun.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void getSingleRun(com.ibm.icu.text.Bidi arg0, byte arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.BidiRun.<init>
        // Доступ к полям: com.ibm.icu.text.Bidi.simpleRuns, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void reorderLine(com.ibm.icu.text.Bidi arg0, byte arg1, byte arg2) {
        // Байткод инструкций: 147
        // Доступ к полям: com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.levels, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.trailingWSStart, com.ibm.icu.text.Bidi.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int getRunFromLogicalIndex(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "Internal ICU error in getRunFr..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.BidiRun.limit, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void getRuns(com.ibm.icu.text.Bidi arg0) {
        // Байткод инструкций: 282
        // Вызовы методов: com.ibm.icu.text.BidiLine.getSingleRun, com.ibm.icu.text.Bidi.getRunsMemory, com.ibm.icu.text.BidiRun.<init>, com.ibm.icu.text.BidiLine.reorderLine, com.ibm.icu.text.BidiLine.getRunFromLogicalIndex и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.direction, com.ibm.icu.text.Bidi.paraLevel, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int[] prepareReorder(byte[] arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 75
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] reorderLogical(byte[] arg0) {
        // Байткод инструкций: 117
        // Вызовы методов: com.ibm.icu.text.BidiLine.prepareReorder и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] reorderVisual(byte[] arg0) {
        // Байткод инструкций: 124
        // Вызовы методов: com.ibm.icu.text.BidiLine.prepareReorder и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getVisualIndex(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 257
        // Вызовы методов: com.ibm.icu.text.BidiLine.getRuns, com.ibm.icu.text.BidiRun.isEvenRun, com.ibm.icu.text.Bidi.IsBidiControlChar и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.direction, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.BidiRun.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getLogicalIndex(com.ibm.icu.text.Bidi arg0, int arg1) {
        // Байткод инструкций: 289
        // Вызовы методов: com.ibm.icu.text.BidiRun.isEvenRun, com.ibm.icu.text.Bidi.IsBidiControlChar и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.Bidi.insertPoints, com.ibm.icu.text.Bidi$InsertPoints.size, com.ibm.icu.text.BidiRun.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] getLogicalMap(com.ibm.icu.text.Bidi arg0) {
        // Байткод инструкций: 276
        // Вызовы методов: java.util.Arrays.fill, com.ibm.icu.text.BidiRun.isEvenRun, com.ibm.icu.text.Bidi.IsBidiControlChar и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.resultLength, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] getVisualMap(com.ibm.icu.text.Bidi arg0) {
        // Байткод инструкций: 340
        // Вызовы методов: com.ibm.icu.text.BidiRun.isEvenRun, com.ibm.icu.text.Bidi.IsBidiControlChar, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.text.Bidi.runs, com.ibm.icu.text.Bidi.length, com.ibm.icu.text.Bidi.resultLength, com.ibm.icu.text.Bidi.runCount, com.ibm.icu.text.BidiRun.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] invertMap(int[] arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.Arrays.fill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
