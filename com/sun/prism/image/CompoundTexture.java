package com.sun.prism.image;

// Декомпилировано с демаппингом из: com/sun/prism/image/CompoundTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CompoundTexture extends com.sun.prism.image.CompoundImage implements com.sun.prism.GraphicsResource {

    // ========== ПОЛЯ ==========
    protected com.sun.prism.Texture[] texTiles;

    // ========== МЕТОДЫ ==========

    public CompoundTexture(com.sun.prism.Image arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.image.CompoundImage.<init>
        // Доступ к полям: com.sun.prism.image.CompoundTexture.tiles, com.sun.prism.image.CompoundTexture.texTiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getTile(int arg0, int arg1, com.sun.prism.ResourceFactory arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.prism.Texture.lock, com.sun.prism.Texture.isSurfaceLost, com.sun.prism.ResourceFactory.createTexture
        // Доступ к полям: com.sun.prism.image.CompoundTexture.uSections, com.sun.prism.image.CompoundTexture.texTiles, com.sun.prism.image.CompoundTexture.tiles, com.sun.prism.Texture$Usage.STATIC, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.prism.Texture.dispose
        // Доступ к полям: com.sun.prism.image.CompoundTexture.texTiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
