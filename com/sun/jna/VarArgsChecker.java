package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/VarArgsChecker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class VarArgsChecker {

    // ========== МЕТОДЫ ==========

    private VarArgsChecker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.VarArgsChecker create() {
        // Байткод инструкций: 36
        // Строковые константы: "isVarArgs"
        // Вызовы методов: java.lang.Class.getMethod, com.sun.jna.VarArgsChecker$RealVarArgsChecker.<init>, com.sun.jna.VarArgsChecker$NoVarArgsChecker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract boolean isVarArgs(java.lang.reflect.Method arg0);

    abstract int fixedArgs(java.lang.reflect.Method arg0);

    VarArgsChecker(com.sun.jna.VarArgsChecker$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.VarArgsChecker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
