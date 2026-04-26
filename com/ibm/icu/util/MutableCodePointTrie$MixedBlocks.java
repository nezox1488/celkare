package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/MutableCodePointTrie$MixedBlocks.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class MutableCodePointTrie$MixedBlocks {

    // ========== ПОЛЯ ==========
    private int[] table;
    private int length;
    private int shift;
    private int mask;
    private int blockLength;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private MutableCodePointTrie$MixedBlocks() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void init(int arg0, int arg1) {
        // Байткод инструкций: 83
        // Числовые константы: 50021, 131071, 200003, 131071, 1500007 и еще 1
        // Вызовы методов: java.util.Arrays.fill и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.shift, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.length, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void extend(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.makeHashCode, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.addEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void extend(char[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.makeHashCode, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.addEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int findBlock(int[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.makeHashCode, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findBlock(char[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.makeHashCode, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findBlock(char[] arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.makeHashCode, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findAllSameBlock(int[] arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.makeHashCode, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int makeHashCode(int[] arg0, int arg1) {
        // Байткод инструкций: 25
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int makeHashCode(char[] arg0, int arg1) {
        // Байткод инструкций: 25
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int makeHashCode(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addEntry(int[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.findEntry
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.$assertionsDisabled, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.shift
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findEntry(int[] arg0, char[] arg1, int[] arg2, char[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 87
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.modulo, com.ibm.icu.util.MutableCodePointTrie.access$000, com.ibm.icu.util.MutableCodePointTrie.access$100, com.ibm.icu.util.MutableCodePointTrie.access$200, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.nextIndex и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.shift, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.length, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int findEntry(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.modulo, com.ibm.icu.util.MutableCodePointTrie.access$300, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.nextIndex и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.shift, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.length, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.table, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.mask, com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.blockLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int nextIndex(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int modulo(int arg0, int arg1) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    MutableCodePointTrie$MixedBlocks(com.ibm.icu.util.MutableCodePointTrie$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.MutableCodePointTrie$MixedBlocks.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
