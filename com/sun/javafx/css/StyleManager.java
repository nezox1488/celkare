package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/StyleManager.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class StyleManager {

    // ========== ПОЛЯ ==========
    private static final java.lang.Object styleLock;
    private static com.sun.javafx.logging.PlatformLogger LOGGER;
    public static final java.util.Map cacheContainerMap;
    public final java.util.List userAgentStylesheetContainers;
    public final java.util.List platformUserAgentStylesheetContainers;
    public boolean hasDefaultUserAgentStylesheet;
    public final java.util.Map stylesheetContainerMap;
    private final com.sun.javafx.css.StyleManager$ImageCache imageCache;
    private static final java.lang.String skinPrefix = "com/sun/javafx/scene/control/skin/";
    private static final java.lang.String skinUtilsClassName = "com.sun.javafx.scene.control.skin.Utils";
    private com.sun.javafx.css.StyleManager$Key key;
    private final java.util.WeakHashMap weakRegionUserAgentStylesheetMap;
    private static javafx.collections.ObservableList errors;
    private static java.util.List cacheMapKey;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static com.sun.javafx.logging.PlatformLogger getLogger() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.util.Logging.getCSSLogger
        // Доступ к полям: com.sun.javafx.css.StyleManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.css.StyleManager getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.css.StyleManager$InstanceHolder.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private StyleManager() {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.HashMap.<init>, com.sun.javafx.css.StyleManager$ImageCache.<init>, java.util.WeakHashMap.<init>
        // Доступ к полям: com.sun.javafx.css.StyleManager.userAgentStylesheetContainers, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager.hasDefaultUserAgentStylesheet, com.sun.javafx.css.StyleManager.stylesheetContainerMap, com.sun.javafx.css.StyleManager.imageCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.css.StyleManager$CacheContainer getCacheContainer(javafx.css.Styleable arg0, javafx.scene.SubScene arg1) {
        // Байткод инструкций: 85
        // Вызовы методов: javafx.scene.SubScene.getRoot, javafx.scene.Node.getScene, javafx.scene.Scene.getRoot, javafx.stage.Window.getScene, java.util.Map.get и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.cacheContainerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.css.StyleCache getSharedCache(javafx.css.Styleable arg0, javafx.scene.SubScene arg1, com.sun.javafx.css.StyleCache$Key arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.css.StyleManager.getCacheContainer, com.sun.javafx.css.StyleManager$CacheContainer.getStyleCache, java.util.Map.get, com.sun.javafx.css.StyleCache.<init>, com.sun.javafx.css.StyleCache$Key.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.css.StyleMap getStyleMap(javafx.css.Styleable arg0, javafx.scene.SubScene arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.css.StyleManager.getCacheContainer, com.sun.javafx.css.StyleManager$CacheContainer.getStyleMap
        // Доступ к полям: com.sun.javafx.css.StyleMap.EMPTY_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forget(javafx.scene.Scene arg0) {
        // Байткод инструкций: 141
        // Вызовы методов: javafx.scene.Scene.getRoot, com.sun.javafx.css.StyleManager.forget, javafx.scene.Scene.getUserAgentStylesheet, java.lang.String.trim, java.lang.String.isEmpty и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.userAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager$StylesheetContainer.parentUsers, com.sun.javafx.css.StyleManager$RefList.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stylesheetsChanged(javafx.scene.Scene arg0, javafx.collections.ListChangeListener$Change arg1) {
        // Байткод инструкций: 89
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.cacheContainerMap, com.sun.javafx.css.StyleManager.stylesheetContainerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void stylesheetRemoved(javafx.scene.Scene arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene.getRoot, com.sun.javafx.css.StyleManager.stylesheetRemoved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forget(javafx.scene.Parent arg0) {
        // Байткод инструкций: 102
        // Вызовы методов: java.util.Map.remove, com.sun.javafx.css.StyleManager$CacheContainer.clearCache, javafx.scene.Parent.getStylesheets, java.util.List.isEmpty, java.util.List.iterator и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.cacheContainerMap, com.sun.javafx.css.StyleManager.stylesheetContainerMap, com.sun.javafx.css.StyleManager$StylesheetContainer.parentUsers, com.sun.javafx.css.StyleManager$RefList.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stylesheetsChanged(javafx.scene.Parent arg0, javafx.collections.ListChangeListener$Change arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.collections.ListChangeListener$Change.reset, javafx.collections.ListChangeListener$Change.next, javafx.collections.ListChangeListener$Change.wasRemoved, javafx.collections.ListChangeListener$Change.getRemoved, java.util.List.iterator и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.stylesheetContainerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void stylesheetRemoved(javafx.scene.Parent arg0, java.lang.String arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.Map.get, com.sun.javafx.css.StyleManager$RefList.remove, java.util.List.isEmpty, com.sun.javafx.css.StyleManager.removeStylesheetContainer
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.stylesheetContainerMap, com.sun.javafx.css.StyleManager$StylesheetContainer.parentUsers, com.sun.javafx.css.StyleManager$RefList.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forget(javafx.scene.SubScene arg0) {
        // Байткод инструкций: 140
        // Вызовы методов: javafx.scene.SubScene.getRoot, com.sun.javafx.css.StyleManager.forget, javafx.scene.SubScene.getUserAgentStylesheet, java.lang.String.trim, java.lang.String.isEmpty и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.userAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager$StylesheetContainer.parentUsers, com.sun.javafx.css.StyleManager$RefList.list
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void removeStylesheetContainer(com.sun.javafx.css.StyleManager$StylesheetContainer arg0) {
        // Байткод инструкций: 173
        // Вызовы методов: java.util.Map.remove, com.sun.javafx.css.SelectorPartitioning.reset, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager.stylesheetContainerMap, com.sun.javafx.css.StyleManager$StylesheetContainer.selectorPartitioning, com.sun.javafx.css.StyleManager.cacheContainerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.Image getCachedImage(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.StyleManager$ImageCache.getCachedImage
        // Доступ к полям: com.sun.javafx.css.StyleManager.imageCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.URL getURL(java.lang.String arg0) {
        // Байткод инструкций: 114
        // Строковые константы: "com/sun/javafx/scene/control/s...", ".css", ".bss" и еще 4
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, java.net.URI.<init>, java.net.URI.isAbsolute, java.lang.String.startsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] calculateCheckSum(java.lang.String arg0) {
        // Байткод инструкций: 101
        // Строковые константы: "file", "MD5"
        // Вызовы методов: java.lang.String.isEmpty, com.sun.javafx.css.StyleManager.getURL, java.net.URL.getProtocol, java.lang.String.equals, java.net.URL.openStream и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.css.Stylesheet loadStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 146
        // Строковые константы: "!/", "jar", "!/" и еще 4
        // Вызовы методов: com.sun.javafx.css.StyleManager.loadStylesheetUnPrivileged, java.io.PrintStream.println, java.lang.String.length, java.lang.String.indexOf, java.net.URI.<init> и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.css.Stylesheet loadStylesheetUnPrivileged(java.lang.String arg0) {
        // Байткод инструкций: 460
        // Строковые константы: ".css", ".bss", ".css" и еще 10
        // Числовые константы: 10.0
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Boolean.booleanValue, java.lang.String.endsWith, com.sun.javafx.css.StyleManager.getURL, java.lang.String.length и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.errors, com.sun.javafx.logging.PlatformLogger$Level.WARNING, com.sun.javafx.css.FontFaceImpl$FontFaceSrcType.URL, com.sun.javafx.logging.PlatformLogger$Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUserAgentStylesheets(java.util.List arg0) {
        // Байткод инструкций: 163
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.String.trim, java.lang.String.isEmpty, java.lang.String.equals и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager$StylesheetContainer.stylesheet, com.sun.javafx.css.StyleManager$StylesheetContainer.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.StyleManager.addUserAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addUserAgentStylesheet(javafx.scene.Scene arg0, java.lang.String arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, com.sun.javafx.css.StyleManager._addUserAgentStylesheet, com.sun.javafx.css.StyleManager.userAgentStylesheetsChanged
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean _addUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.String.equals, com.sun.javafx.css.StyleManager.loadStylesheet, javafx.css.Stylesheet.setOrigin и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, javafx.css.StyleOrigin.USER_AGENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addUserAgentStylesheet(javafx.scene.Scene arg0, javafx.css.Stylesheet arg1) {
        // Байткод инструкций: 84
        // Строковые константы: "null arg ua_stylesheet", ""
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, javafx.css.Stylesheet.getUrl, java.lang.String.trim, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, javafx.css.StyleOrigin.USER_AGENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDefaultUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.StyleManager.setDefaultUserAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDefaultUserAgentStylesheet(javafx.scene.Scene arg0, java.lang.String arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, com.sun.javafx.css.StyleManager._setDefaultUserAgentStylesheet, com.sun.javafx.css.StyleManager.userAgentStylesheetsChanged
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean _setDefaultUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 128
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.String.equals, java.util.List.remove, java.util.List.set и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager.hasDefaultUserAgentStylesheet, javafx.css.StyleOrigin.USER_AGENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void removeUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.String.trim, java.lang.String.isEmpty, java.util.List.size, javafx.application.Application.getUserAgentStylesheet, java.lang.String.equals и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDefaultUserAgentStylesheet(javafx.css.Stylesheet arg0) {
        // Байткод инструкций: 129
        // Строковые константы: ""
        // Вызовы методов: javafx.css.Stylesheet.getUrl, java.lang.String.trim, java.util.List.size, java.util.List.get, java.lang.String.equals и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers, com.sun.javafx.css.StyleManager$StylesheetContainer.fname, com.sun.javafx.css.StyleManager.hasDefaultUserAgentStylesheet, javafx.css.StyleOrigin.USER_AGENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void userAgentStylesheetsChanged() {
        // Байткод инструкций: 76
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.cacheContainerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.List processStylesheets(java.util.List arg0, javafx.scene.Parent arg1) {
        // Байткод инструкций: 126
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.size, java.util.List.get, java.util.Map.containsKey, java.util.Map.get и другие...
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.stylesheetContainerMap, com.sun.javafx.css.StyleManager$StylesheetContainer.checksumInvalid, com.sun.javafx.css.StyleManager$StylesheetContainer.checksum, com.sun.javafx.css.StyleManager$StylesheetContainer.parentUsers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List gatherParentStylesheets(javafx.scene.Parent arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Collections.emptyList, com.sun.javafx.scene.ParentHelper.getAllParentStylesheets, java.util.List.isEmpty, com.sun.javafx.css.StyleManager.processStylesheets
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List gatherSceneStylesheets(javafx.scene.Scene arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Collections.emptyList, javafx.scene.Scene.getStylesheets, java.util.List.isEmpty, javafx.scene.Scene.getRoot, com.sun.javafx.css.StyleManager.processStylesheets
        // Доступ к полям: com.sun.javafx.css.StyleManager.styleLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.css.StyleMap findMatchingStyles(javafx.scene.Node arg0, javafx.scene.SubScene arg1, java.util.Set[] arg2) {
        // Байткод инструкций: 599
        // Вызовы методов: javafx.scene.Node.getScene, com.sun.javafx.css.StyleManager.getCacheContainer, javafx.scene.Node.toString, java.lang.AssertionError.<init>, javafx.scene.Node.getParent и другие...
        // Доступ к полям: com.sun.javafx.css.StyleMap.EMPTY_MAP, com.sun.javafx.css.StyleManager.$assertionsDisabled, com.sun.javafx.css.StyleManager.styleLock, com.sun.javafx.css.StyleManager.weakRegionUserAgentStylesheetMap, com.sun.javafx.css.StyleManager.platformUserAgentStylesheetContainers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.collections.ObservableList errorsProperty() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.collections.FXCollections.observableArrayList
        // Доступ к полям: com.sun.javafx.css.StyleManager.errors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.collections.ObservableList getErrors() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.css.StyleManager.errors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$loadStylesheetUnPrivileged$3(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "binary.css", ".bss"
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.endsWith, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.css.Stylesheet lambda$loadStylesheet$2(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.css.StyleManager.loadStylesheetUnPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.jar.JarFile lambda$loadStylesheet$1(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.jar.JarFile.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.net.URI lambda$loadStylesheet$0() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Class.getProtectionDomain, java.security.ProtectionDomain.getCodeSource, java.security.CodeSource.getLocation, java.net.URL.toURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
