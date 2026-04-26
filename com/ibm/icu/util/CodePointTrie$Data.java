package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/CodePointTrie$Data.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class CodePointTrie$Data {

    // ========== МЕТОДЫ ==========

    private CodePointTrie$Data() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.ibm.icu.util.CodePointTrie$ValueWidth getValueWidth();

    abstract int getDataLength();

    abstract int getFromIndex(int arg0);

    abstract int write(java.io.DataOutputStream arg0) throws java.io.IOException;

    CodePointTrie$Data(com.ibm.icu.util.CodePointTrie$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.util.CodePointTrie$Data.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
