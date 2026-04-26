package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CodePointTrie$Fast8.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CodePointTrie$Fast8 extends com.ibm.icu.util.CodePointTrie$Fast {

    // ========== ПОЛЯ ==========
    private final byte[] dataArray;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CodePointTrie$Fast8(char[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Data8.<init>, com.ibm.icu.util.CodePointTrie$Fast.<init>
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Fast8.dataArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.CodePointTrie$Fast8 fromBinary(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.fromBinary
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Type.FAST, com.ibm.icu.util.CodePointTrie$ValueWidth.BITS_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int get(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Fast8.cpIndex
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Fast8.dataArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int bmpGet(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 65535
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.CodePointTrie$Fast8.fastIndex
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Fast8.$assertionsDisabled, com.ibm.icu.util.CodePointTrie$Fast8.dataArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int suppGet(int arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 65536, 1114111
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.CodePointTrie$Fast8.smallIndex
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Fast8.$assertionsDisabled, com.ibm.icu.util.CodePointTrie$Fast8.dataArray, com.ibm.icu.util.CodePointTrie$Type.FAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
