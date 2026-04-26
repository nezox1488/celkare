package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/RegionImageCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class RegionImageCache {

    // ========== ПОЛЯ ==========
    private static final int MAX_SIZE = 90000;
    private static final int WIDTH = 1024;
    private static final int HEIGHT = 1024;
    private java.util.HashMap imageMap;
    private com.sun.prism.RTTexture backingStore;
    private com.sun.prism.impl.packrect.RectanglePacker hPacker;
    private com.sun.prism.impl.packrect.RectanglePacker vPacker;

    // ========== МЕТОДЫ ==========

    RegionImageCache(com.sun.prism.ResourceFactory arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.prism.ResourceFactory.isWrapModeSupported, com.sun.prism.ResourceFactory.createRTTexture, com.sun.prism.RTTexture.contentsUseful и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.RegionImageCache.imageMap, com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED, com.sun.javafx.sg.prism.RegionImageCache.backingStore, com.sun.javafx.sg.prism.RegionImageCache.hPacker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isImageCachable(int arg0, int arg1) {
        // Байткод инструкций: 23
        // Числовые константы: 90000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.sun.prism.RTTexture getBackingStore() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.RegionImageCache.backingStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean getImageLocation(java.lang.Integer arg0, com.sun.javafx.geom.Rectangle arg1, javafx.scene.layout.Background arg2, com.sun.javafx.geom.Shape arg3, com.sun.prism.Graphics arg4) {
        // Байткод инструкций: 98
        // Строковые константы: "Region image cache flushed"
        // Вызовы методов: java.util.HashMap.get, com.sun.javafx.sg.prism.RegionImageCache$CachedImage.equals, com.sun.prism.impl.packrect.RectanglePacker.add, com.sun.prism.Graphics.sync, com.sun.prism.impl.packrect.RectanglePacker.clear и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.RegionImageCache.imageMap, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.sg.prism.RegionImageCache$CachedImage.x, com.sun.javafx.geom.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
