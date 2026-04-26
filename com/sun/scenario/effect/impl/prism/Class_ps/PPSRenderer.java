package com.sun.scenario.effect.impl.prism.ps;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/prism/ps/PPSRenderer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PPSRenderer extends com.sun.scenario.effect.impl.prism.PrRenderer {

    // ========== ПОЛЯ ==========
    private com.sun.prism.ResourceFactory field146;
    private com.sun.glass.ui.Screen screen;
    private final com.sun.scenario.effect.impl.hw.ShaderSource shaderSource;
    private com.sun.scenario.effect.impl.Renderer$RendererState state;
    private boolean needsSWDispMap;
    private final com.sun.prism.ResourceFactoryListener listener;

    // ========== МЕТОДЫ ==========

    private PPSRenderer(com.sun.glass.ui.Screen arg0, com.sun.scenario.effect.impl.hw.ShaderSource arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrRenderer.<init>, com.sun.scenario.effect.impl.prism.ps.PPSRenderer$1.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.listener, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.shaderSource, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.screen, com.sun.scenario.effect.impl.Renderer$RendererState.NOTREADY, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean validate() {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.getRendererState, com.sun.scenario.effect.impl.Renderer$RendererState.ordinal, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.getResourceFactory, com.sun.prism.ResourceFactory.isDisposed и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer$2.$SwitchMap$com$sun$scenario$effect$impl$Renderer$RendererState, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.screen, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.listener, com.sun.prism.PixelFormat.FLOAT_XYZW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.scenario.effect.impl.prism.PrDrawable createDrawable(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.ps.PPSDrawable.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.hw.ShaderSource.getAccelType
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.shaderSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.sun.scenario.effect.impl.Renderer$RendererState getRendererState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.scenario.effect.impl.Renderer getBackupRenderer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void dispose() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.getPeers, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.scenario.effect.impl.EffectPeer.dispose
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer$RendererState.DISPOSED, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.state, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.listener, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.screen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final synchronized void markLost() {
        // Байткод инструкций: 14
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.state, com.sun.scenario.effect.impl.Renderer$RendererState.NOTREADY, com.sun.scenario.effect.impl.Renderer$RendererState.OK, com.sun.scenario.effect.impl.Renderer$RendererState.LOST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCompatibleWidth(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.ps.PPSDrawable.getCompatibleWidth
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCompatibleHeight(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.ps.PPSDrawable.getCompatibleHeight
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.sun.scenario.effect.impl.prism.ps.PPSDrawable createCompatibleImage(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.ps.PPSDrawable.create
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.prism.ps.PPSDrawable getCompatibleImage(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.PrRenderer.getCompatibleImage, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.markLost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.LockableResource createFloatTexture(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.prism.ResourceFactory.createFloatTexture, com.sun.scenario.effect.impl.prism.PrTexture.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void updateFloatTexture(com.sun.scenario.effect.LockableResource arg0, com.sun.scenario.effect.FloatMap arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.FloatMap.getBuffer, com.sun.scenario.effect.FloatMap.getWidth, com.sun.scenario.effect.FloatMap.getHeight, com.sun.prism.Image.fromFloatMapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.ps.Shader createShader(java.lang.String arg0, java.util.Map arg1, java.util.Map arg2, boolean arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, java.io.PrintStream.println, com.sun.scenario.effect.impl.hw.ShaderSource.loadSource, java.util.Map.keySet, java.util.Set.size
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.shaderSource, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.rf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.scenario.effect.impl.EffectPeer createIntrinsicPeer(com.sun.scenario.effect.FilterContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.scenario.effect.impl.EffectPeer createPlatformPeer(com.sun.scenario.effect.FilterContext arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.lang.Exception.getMessage, java.io.PrintStream.println и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.scenario.effect.impl.EffectPeer createPeer(com.sun.scenario.effect.FilterContext arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "DisplacementMap"
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrRenderer.isIntrinsicPeer, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.createIntrinsicPeer, java.lang.String.equals, com.sun.scenario.effect.impl.prism.PrFilterContext.getSoftwareInstance, com.sun.scenario.effect.impl.prism.ps.PPStoPSWDisplacementMapPeer.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.needsSWDispMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isImageDataCompatible(com.sun.scenario.effect.ImageData arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.getRendererState, com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.Filterable.isLost
        // Доступ к полям: com.sun.scenario.effect.impl.Renderer$RendererState.OK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clearImage(com.sun.scenario.effect.Filterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSDrawable.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData createImageData(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1) {
        // Байткод инструкций: 96
        // Строковые константы: "Identity source must be PrImag..."
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, java.lang.IllegalArgumentException.<init>, com.sun.scenario.effect.impl.prism.PrImage.getImage, com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight и другие...
        // Доступ к полям: com.sun.prism.Texture$Usage.DEFAULT, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Filterable transform(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.Filterable arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.javafx.geom.Rectangle arg4) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.getCompatibleImage, com.sun.scenario.effect.impl.prism.ps.PPSDrawable.createGraphics, com.sun.prism.Graphics.translate, com.sun.prism.Graphics.transform и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData transform(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.ImageData arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.javafx.geom.Rectangle arg4) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.validate, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.getCompatibleImage, com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.impl.prism.ps.PPSDrawable.createGraphics, com.sun.prism.Graphics.translate и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.scenario.effect.impl.hw.ShaderSource createShaderSource(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredConstructor, java.lang.reflect.Constructor.newInstance, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.scenario.effect.impl.Renderer createRenderer(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "com.sun.scenario.effect.impl.h...", "com.sun.scenario.effect.impl.e...", "Unknown GraphicsPipeline"
        // Вызовы методов: com.sun.scenario.effect.FilterContext.getReferent, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.supportsShader, com.sun.scenario.effect.impl.prism.ps.PPSRenderer.createShaderSource, java.lang.InternalError.<init> и другие...
        // Доступ к полям: com.sun.prism.GraphicsPipeline$ShaderType.HLSL, com.sun.prism.GraphicsPipeline$ShaderModel.SM3, com.sun.prism.GraphicsPipeline$ShaderType.GLSL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.PoolFilterable getCompatibleImage(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.getCompatibleImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.PoolFilterable createCompatibleImage(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.prism.ps.PPSRenderer.createCompatibleImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
