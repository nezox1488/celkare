package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/StyleManager$CacheContainer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class StyleManager$CacheContainer {

    // ========== ПОЛЯ ==========
    private java.util.Map styleCache;
    private java.util.Map cacheMap;
    private java.util.List styleMapList;
    private java.util.Map inlineStylesCache;
    private int styleMapId;
    private int baseStyleMapId;

    // ========== МЕТОДЫ ==========

    StyleManager$CacheContainer() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.styleMapId, com.sun.javafx.css.StyleManager$CacheContainer.baseStyleMapId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Map getStyleCache() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.HashMap.<init>
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.styleCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map getCacheMap(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 137
        // Вызовы методов: java.util.HashMap.<init>, java.util.List.isEmpty, java.lang.String.isEmpty, java.util.Map.get, java.util.Map.put и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.cacheMap, com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.cacheMapKey, com.sun.javafx.css.StyleManager$StylesheetContainer.fname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List getStyleMapList() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.styleMapList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int nextSmapId() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.css.StyleManager$CacheContainer.getStyleMapList, java.util.List.size
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.baseStyleMapId, com.sun.javafx.css.StyleManager$CacheContainer.styleMapId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addStyleMap(com.sun.javafx.css.StyleMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.css.StyleManager$CacheContainer.getStyleMapList, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.css.StyleMap getStyleMap(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.css.StyleManager$CacheContainer.getStyleMapList, java.util.List.size, java.util.List.get
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.baseStyleMapId, com.sun.javafx.css.StyleMap.EMPTY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clearCache() {
        // Байткод инструкций: 37
        // Числовые константы: 1879048185
        // Вызовы методов: java.util.Map.clear, java.util.List.clear
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.cacheMap, com.sun.javafx.css.StyleManager$CacheContainer.styleCache, com.sun.javafx.css.StyleManager$CacheContainer.styleMapList, com.sun.javafx.css.StyleManager$CacheContainer.styleMapId, com.sun.javafx.css.StyleManager$CacheContainer.baseStyleMapId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.css.Selector getInlineStyleSelector(java.lang.String arg0) {
        // Байткод инструкций: 108
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, java.util.Map.containsKey, java.util.Map.get, java.util.HashMap.<init> и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager$CacheContainer.inlineStylesCache, javafx.css.StyleOrigin.INLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
