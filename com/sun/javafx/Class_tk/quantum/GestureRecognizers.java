package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GestureRecognizers.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GestureRecognizers implements com.sun.javafx.tk.quantum.GestureRecognizer {

    // ========== ПОЛЯ ==========
    private java.util.Collection recognizers;
    private com.sun.javafx.tk.quantum.GestureRecognizer[] workList;

    // ========== МЕТОДЫ ==========

    GestureRecognizers() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.Vector.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GestureRecognizers.recognizers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(com.sun.javafx.tk.quantum.GestureRecognizer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.GestureRecognizers.contains, java.util.Collection.add
        // Доступ к полям: com.sun.javafx.tk.quantum.GestureRecognizers.recognizers, com.sun.javafx.tk.quantum.GestureRecognizers.workList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void remove(com.sun.javafx.tk.quantum.GestureRecognizer arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.GestureRecognizers.contains, java.util.Collection.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.GestureRecognizers.recognizers, com.sun.javafx.tk.quantum.GestureRecognizers.workList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean contains(com.sun.javafx.tk.quantum.GestureRecognizer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Collection.contains
        // Доступ к полям: com.sun.javafx.tk.quantum.GestureRecognizers.recognizers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.javafx.tk.quantum.GestureRecognizer[] synchWorkList() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Collection.toArray
        // Доступ к полям: com.sun.javafx.tk.quantum.GestureRecognizers.workList, com.sun.javafx.tk.quantum.GestureRecognizers.recognizers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void notifyBeginTouchEvent(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.tk.quantum.GestureRecognizers.synchWorkList, com.sun.javafx.tk.quantum.GestureRecognizer.notifyBeginTouchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(long arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.tk.quantum.GestureRecognizers.synchWorkList, com.sun.javafx.tk.quantum.GestureRecognizer.notifyNextTouchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEndTouchEvent(long arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.tk.quantum.GestureRecognizers.synchWorkList, com.sun.javafx.tk.quantum.GestureRecognizer.notifyEndTouchEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
