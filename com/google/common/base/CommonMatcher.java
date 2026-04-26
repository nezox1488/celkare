package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CommonMatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class CommonMatcher {

    // ========== МЕТОДЫ ==========

    CommonMatcher() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean matches();

    abstract boolean find();

    abstract boolean find(int arg0);

    abstract java.lang.String replaceAll(java.lang.String arg0);

    abstract int end();

    abstract int start();

}
