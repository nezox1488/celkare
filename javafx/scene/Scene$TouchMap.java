package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$TouchMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$TouchMap {

    // ========== ПОЛЯ ==========
    private static final int FAST_THRESHOLD = 10;
    int[] fastMap;
    java.util.Map slowMap;
    java.util.List order;
    java.util.List removed;
    int counter;
    int active;

    // ========== МЕТОДЫ ==========

    private Scene$TouchMap() {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.LinkedList.<init>, java.util.ArrayList.<init> и другие...
        // Доступ к полям: javafx.scene.Scene$TouchMap.fastMap, javafx.scene.Scene$TouchMap.slowMap, javafx.scene.Scene$TouchMap.order, javafx.scene.Scene$TouchMap.removed, javafx.scene.Scene$TouchMap.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int add(long arg0) {
        // Байткод инструкций: 45
        // Числовые константы: 10
        // Вызовы методов: java.lang.Long.valueOf, java.lang.Integer.valueOf, java.util.Map.put, java.util.List.add
        // Доступ к полям: javafx.scene.Scene$TouchMap.counter, javafx.scene.Scene$TouchMap.active, javafx.scene.Scene$TouchMap.fastMap, javafx.scene.Scene$TouchMap.slowMap, javafx.scene.Scene$TouchMap.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void remove(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Long.valueOf, java.util.List.add
        // Доступ к полям: javafx.scene.Scene$TouchMap.removed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int get(long arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "Platform reported wrong touch ...", "Platform reported wrong touch ..."
        // Числовые константы: 10
        // Вызовы методов: java.lang.RuntimeException.<init>, java.lang.Long.valueOf, java.util.Map.get, java.lang.Integer.intValue
        // Доступ к полям: javafx.scene.Scene$TouchMap.fastMap, javafx.scene.Scene$TouchMap.slowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOrder(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.List.indexOf
        // Доступ к полям: javafx.scene.Scene$TouchMap.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean cleanup() {
        // Байткод инструкций: 67
        // Числовые константы: 10
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Long.longValue, javafx.scene.Scene$TouchMap.get и другие...
        // Доступ к полям: javafx.scene.Scene$TouchMap.removed, javafx.scene.Scene$TouchMap.active, javafx.scene.Scene$TouchMap.order, javafx.scene.Scene$TouchMap.fastMap, javafx.scene.Scene$TouchMap.slowMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
