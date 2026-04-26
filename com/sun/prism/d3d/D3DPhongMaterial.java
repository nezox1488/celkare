package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DPhongMaterial.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DPhongMaterial extends com.sun.prism.impl.BasePhongMaterial implements com.sun.prism.PhongMaterial {

    // ========== ПОЛЯ ==========
    static int count;
    private final com.sun.prism.d3d.D3DContext context;
    private final long nativeHandle;
    private com.sun.prism.TextureMap[] maps;

    // ========== МЕТОДЫ ==========

    private D3DPhongMaterial(com.sun.prism.d3d.D3DContext arg0, long arg1, com.sun.prism.impl.Disposer$Record arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.impl.BasePhongMaterial.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.MAX_MAP_TYPE, com.sun.prism.d3d.D3DPhongMaterial.maps, com.sun.prism.d3d.D3DPhongMaterial.context, com.sun.prism.d3d.D3DPhongMaterial.nativeHandle, com.sun.prism.d3d.D3DPhongMaterial.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.d3d.D3DPhongMaterial create(com.sun.prism.d3d.D3DContext arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.d3d.D3DContext.createD3DPhongMaterial, com.sun.prism.d3d.D3DPhongMaterial$D3DPhongMaterialDisposerRecord.<init>, com.sun.prism.d3d.D3DPhongMaterial.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getNativeHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setDiffuseColor(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setDiffuseColor
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.context, com.sun.prism.d3d.D3DPhongMaterial.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSpecularColor(boolean arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setSpecularColor
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.context, com.sun.prism.d3d.D3DPhongMaterial.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTextureMap(com.sun.prism.TextureMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.TextureMap.getType, com.sun.prism.PhongMaterial$MapType.ordinal
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.maps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.Texture setupTexture(com.sun.prism.TextureMap arg0, boolean arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.prism.TextureMap.getImage, com.sun.prism.d3d.D3DContext.getResourceFactory, com.sun.prism.d3d.D3DResourceFactory.getCachedTexture, com.sun.prism.d3d.D3DTexture.getNativeTextureObject, com.sun.prism.TextureMap.getType
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.context, com.sun.prism.Texture$WrapMode.REPEAT, com.sun.prism.d3d.D3DPhongMaterial.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void lockTextureMaps() {
        // Байткод инструкций: 80
        // Строковые константы: "Warning: Low on texture resour..."
        // Вызовы методов: com.sun.prism.TextureMap.getTexture, com.sun.prism.TextureMap.isDirty, com.sun.prism.Texture.lock, com.sun.prism.Texture.isSurfaceLost, com.sun.prism.d3d.D3DPhongMaterial.setupTexture и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.MAX_MAP_TYPE, com.sun.prism.d3d.D3DPhongMaterial.maps, com.sun.prism.PhongMaterial.DIFFUSE, com.sun.prism.PhongMaterial.SELF_ILLUM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unlockTextureMaps() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.TextureMap.getTexture, com.sun.prism.Texture.unlock
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.MAX_MAP_TYPE, com.sun.prism.d3d.D3DPhongMaterial.maps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.isDisposed
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.Disposer$Record.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.disposerRecord, com.sun.prism.d3d.D3DPhongMaterial.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.d3d.D3DPhongMaterial.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
