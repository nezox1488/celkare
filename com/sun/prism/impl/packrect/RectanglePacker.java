package com.sun.prism.impl.packrect;

// Декомпилировано с демаппингом из: com/sun/prism/impl/packrect/RectanglePacker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class RectanglePacker {

    // ========== ПОЛЯ ==========
    private com.sun.prism.Texture backingStore;
    private java.util.List levels;
    private static final int MIN_SIZE = 8;
    private static final int ROUND_UP = 4;
    private int recentUsedLevelIndex;
    private int length;
    private int size;
    private int sizeOffset;
    private int x;
    private int y;
    private boolean vertical;

    // ========== МЕТОДЫ ==========

    public RectanglePacker(com.sun.prism.Texture arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.sun.prism.impl.packrect.RectanglePacker.levels, com.sun.prism.impl.packrect.RectanglePacker.recentUsedLevelIndex, com.sun.prism.impl.packrect.RectanglePacker.backingStore, com.sun.prism.impl.packrect.RectanglePacker.length, com.sun.prism.impl.packrect.RectanglePacker.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RectanglePacker(com.sun.prism.Texture arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.packrect.RectanglePacker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.prism.Texture getBackingStore() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.packrect.RectanglePacker.backingStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean add(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 211
        // Вызовы методов: java.util.List.size, java.util.List.get, com.sun.prism.impl.packrect.RectanglePacker.binarySearch, com.sun.prism.impl.packrect.Level.add, com.sun.prism.impl.packrect.Level.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.packrect.RectanglePacker.vertical, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.width, com.sun.prism.impl.packrect.RectanglePacker.length, com.sun.prism.impl.packrect.RectanglePacker.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.clear
        // Доступ к полям: com.sun.prism.impl.packrect.RectanglePacker.levels, com.sun.prism.impl.packrect.RectanglePacker.sizeOffset, com.sun.prism.impl.packrect.RectanglePacker.recentUsedLevelIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.Texture.dispose
        // Доступ к полям: com.sun.prism.impl.packrect.RectanglePacker.backingStore, com.sun.prism.impl.packrect.RectanglePacker.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int binarySearch(java.util.List arg0, int arg1) {
        // Байткод инструкций: 74
        // Вызовы методов: java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: com.sun.prism.impl.packrect.Level.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
