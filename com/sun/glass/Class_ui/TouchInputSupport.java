package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/TouchInputSupport.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TouchInputSupport {

    // ========== ПОЛЯ ==========
    private int touchCount;
    private boolean filterTouchCoordinates;
    private java.util.Map touch;
    private com.sun.glass.ui.TouchInputSupport$TouchCountListener listener;
    private int curTouchCount;
    private com.sun.glass.ui.View curView;
    private int curModifiers;
    private boolean curIsDirect;

    // ========== МЕТОДЫ ==========

    public TouchInputSupport(com.sun.glass.ui.TouchInputSupport$TouchCountListener arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread, java.util.HashMap.<init>
        // Доступ к полям: com.sun.glass.ui.TouchInputSupport.touchCount, com.sun.glass.ui.TouchInputSupport.listener, com.sun.glass.ui.TouchInputSupport.filterTouchCoordinates, com.sun.glass.ui.TouchInputSupport.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTouchCount() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.TouchInputSupport.touchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void notifyBeginTouchEvent(com.sun.glass.ui.View arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 103
        // Вызовы методов: com.sun.glass.ui.View.isClosed, com.sun.glass.ui.View.notifyBeginTouchEvent, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.glass.ui.TouchInputSupport.curView, com.sun.glass.ui.TouchInputSupport.touchCount, com.sun.glass.ui.TouchInputSupport.touch, com.sun.glass.ui.TouchInputSupport$TouchCoord.x, com.sun.glass.ui.TouchInputSupport$TouchCoord.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEndTouchEvent(com.sun.glass.ui.View arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.glass.ui.View.notifyEndTouchEvent, com.sun.glass.ui.TouchInputSupport$TouchCountListener.touchCountChanged
        // Доступ к полям: com.sun.glass.ui.TouchInputSupport.curTouchCount, com.sun.glass.ui.TouchInputSupport.touchCount, com.sun.glass.ui.TouchInputSupport.listener, com.sun.glass.ui.TouchInputSupport.curView, com.sun.glass.ui.TouchInputSupport.curModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(com.sun.glass.ui.View arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 52
        // Вызовы методов: java.io.PrintStream.println, com.sun.glass.ui.TouchInputSupport.filterTouchInputState, com.sun.glass.ui.View.notifyNextTouchEvent и другие...
        // Доступ к полям: com.sun.glass.ui.TouchInputSupport.touchCount, java.lang.System.err, com.sun.glass.ui.TouchInputSupport.filterTouchCoordinates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int filterTouchInputState(int arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.remove, java.util.Map.get, com.sun.glass.ui.TouchInputSupport$TouchCoord.<init>, java.util.Map.put и другие...
        // Доступ к полям: com.sun.glass.ui.TouchInputSupport.touch, com.sun.glass.ui.TouchInputSupport$TouchCoord.x, com.sun.glass.ui.TouchInputSupport$TouchCoord.y, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
