package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CodePointTrie$Fast.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CodePointTrie$Fast extends com.ibm.icu.util.CodePointTrie {

    // ========== МЕТОДЫ ==========

    private CodePointTrie$Fast(char[] arg0, com.ibm.icu.util.CodePointTrie$Data arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.CodePointTrie$Fast fromBinary(com.ibm.icu.util.CodePointTrie$ValueWidth arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CodePointTrie.fromBinary
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Type.FAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.ibm.icu.util.CodePointTrie$Type getType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Type.FAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int bmpGet(int arg0);

    public abstract int suppGet(int arg0);

    protected final int cpIndex(int arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 65535, 1114111
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Fast.fastIndex, com.ibm.icu.util.CodePointTrie$Fast.smallIndex
        // Доступ к полям: com.ibm.icu.util.CodePointTrie$Type.FAST, com.ibm.icu.util.CodePointTrie$Fast.dataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.ibm.icu.util.CodePointMap$StringIterator stringIterator(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Fast$FastStringIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    CodePointTrie$Fast(char[] arg0, com.ibm.icu.util.CodePointTrie$Data arg1, int arg2, int arg3, int arg4, com.ibm.icu.util.CodePointTrie$1 arg5) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Fast.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
