package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseResourceFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseResourceFactory implements com.sun.prism.ResourceFactory {

    // ========== ПОЛЯ ==========
    private final java.util.Map clampTexCache;
    private final java.util.Map repeatTexCache;
    private final java.util.Map mipmapTexCache;
    private final java.util.WeakHashMap listenerMap;
    private boolean disposed;
    private com.sun.prism.Texture regionTexture;
    private com.sun.prism.Texture glyphTexture;
    private boolean superShaderAllowed;

    // ========== МЕТОДЫ ==========

    public BaseResourceFactory() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.WeakHashMap.<init>, com.sun.prism.impl.BaseResourceFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BaseResourceFactory(java.util.Map arg0, java.util.Map arg1, java.util.Map arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.util.WeakHashMap.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.listenerMap, com.sun.prism.impl.BaseResourceFactory.disposed, com.sun.prism.impl.BaseResourceFactory.clampTexCache, com.sun.prism.impl.BaseResourceFactory.repeatTexCache, com.sun.prism.impl.BaseResourceFactory.mipmapTexCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFactoryListener(com.sun.prism.ResourceFactoryListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.WeakHashMap.put
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.listenerMap, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeFactoryListener(com.sun.prism.ResourceFactoryListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.WeakHashMap.remove
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.listenerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDeviceReady() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.isDisposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void clearTextureCache() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.clearTextureCache
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.clampTexCache, com.sun.prism.impl.BaseResourceFactory.repeatTexCache, com.sun.prism.impl.BaseResourceFactory.mipmapTexCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void clearTextureCache(java.util.Map arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.prism.Texture.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.prism.ResourceFactoryListener[] getFactoryListeners() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.WeakHashMap.keySet, java.util.Set.toArray
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.listenerMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void disposeResources() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Map.clear, com.sun.prism.Texture.dispose
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.clampTexCache, com.sun.prism.impl.BaseResourceFactory.repeatTexCache, com.sun.prism.impl.BaseResourceFactory.mipmapTexCache, com.sun.prism.impl.BaseResourceFactory.regionTexture, com.sun.prism.impl.BaseResourceFactory.glyphTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyReset() {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.disposeResources, com.sun.prism.impl.BaseResourceFactory.getFactoryListeners, com.sun.prism.ResourceFactoryListener.factoryReset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.disposeResources, com.sun.prism.impl.BaseResourceFactory.getFactoryListeners, com.sun.prism.ResourceFactoryListener.factoryReleased
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.disposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long sizeWithMipMap(int arg0, int arg1, com.sun.prism.PixelFormat arg2) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public com.sun.prism.Texture getCachedTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.checkDisposed, com.sun.prism.impl.BaseResourceFactory.getCachedTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture getCachedTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$WrapMode arg1, boolean arg2) {
        // Байткод инструкций: 243
        // Строковые константы: "Image must be non-null"
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.checkDisposed, java.lang.IllegalArgumentException.<init>, java.util.Map.get, com.sun.prism.Texture.lock, com.sun.prism.Texture.isSurfaceLost и другие...
        // Доступ к полям: com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.prism.impl.BaseResourceFactory.clampTexCache, com.sun.prism.Texture$WrapMode.REPEAT, com.sun.prism.impl.BaseResourceFactory.mipmapTexCache, com.sun.prism.impl.BaseResourceFactory.repeatTexCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.checkDisposed, com.sun.prism.impl.BaseResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.checkDisposed, com.sun.prism.Image.getPixelFormat, com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.impl.BaseResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createMaskTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.createTexture
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.Texture$Usage.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createFloatTexture(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.createTexture
        // Доступ к полям: com.sun.prism.PixelFormat.FLOAT_XYZW, com.sun.prism.Texture$Usage.DEFAULT, com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRegionTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.checkDisposed
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.regionTexture, com.sun.prism.impl.PrismSettings.superShader, com.sun.prism.impl.BaseResourceFactory.glyphTexture, com.sun.prism.impl.BaseResourceFactory.superShaderAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getRegionTexture() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.regionTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGlyphTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.checkDisposed
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.glyphTexture, com.sun.prism.impl.PrismSettings.superShader, com.sun.prism.impl.BaseResourceFactory.regionTexture, com.sun.prism.impl.BaseResourceFactory.superShaderAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Texture getGlyphTexture() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.glyphTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSuperShaderAllowed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.superShaderAllowed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean canClampToZero() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean canClampToEdge() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean canRepeat() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWrapModeSupported(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "Cannot test support for simula..."
        // Вызовы методов: com.sun.prism.Texture$WrapMode.ordinal, com.sun.prism.impl.BaseResourceFactory.canClampToEdge, com.sun.prism.impl.BaseResourceFactory.canRepeat, com.sun.prism.impl.BaseResourceFactory.canClampToZero, java.lang.InternalError.<init>
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory$1.$SwitchMap$com$sun$prism$Texture$WrapMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDisposed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseResourceFactory.disposed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean checkDisposed() {
        // Байткод инструкций: 19
        // Строковые константы: "attempt to use resource after ..."
        // Вызовы методов: com.sun.prism.impl.BaseResourceFactory.isDisposed, java.lang.IllegalStateException.<init>, java.lang.RuntimeException.printStackTrace
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
