package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DResourceFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DResourceFactory extends com.sun.prism.impl.ps.BaseShaderFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.Map clampTexCache;
    private static final java.util.Map repeatTexCache;
    private static final java.util.Map mipmapTexCache;
    private final com.sun.prism.d3d.D3DContext context;
    private final int maxTextureSize;
    private final java.util.LinkedList records;
    static final int STATS_FREQUENCY;
    private int nFrame;
    private com.sun.prism.d3d.D3DFrameStats frameStats;

    // ========== МЕТОДЫ ==========

    D3DResourceFactory(long arg0, com.sun.glass.ui.Screen arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "prism.noclamptozero not suppor..."
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderFactory.<init>, java.util.LinkedList.<init>, com.sun.prism.d3d.D3DContext.<init>, com.sun.prism.d3d.D3DContext.initState, com.sun.prism.d3d.D3DResourceFactory.computeMaxTextureSize
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.clampTexCache, com.sun.prism.d3d.D3DResourceFactory.repeatTexCache, com.sun.prism.d3d.D3DResourceFactory.mipmapTexCache, com.sun.prism.d3d.D3DResourceFactory.records, com.sun.prism.d3d.D3DResourceFactory.nFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.d3d.D3DContext getContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.impl.TextureResourcePool getTextureResourcePool() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.d3d.D3DVramPool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void displayPrismStatistics() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.prism.d3d.D3DContext.getFrameStats, com.sun.prism.d3d.D3DFrameStats.toDebugString, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.STATS_FREQUENCY, com.sun.prism.d3d.D3DResourceFactory.nFrame, com.sun.prism.d3d.D3DResourceFactory.context, com.sun.prism.d3d.D3DResourceFactory.frameStats, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDeviceReady() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.isDisposed, com.sun.prism.d3d.D3DResourceFactory.displayPrismStatistics, com.sun.prism.d3d.D3DContext.testLostStateAndReset
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int nextPowerOfTwo(int arg0, int arg1) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isCompatibleTexture(com.sun.prism.Texture arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.d3d.D3DTexture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.d3d.D3DTexture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 113
        // Строковые константы: "MULTI_YCbCr_420 textures requi..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DResourceFactory.isFormatSupported, java.lang.UnsupportedOperationException.<init>, com.sun.prism.d3d.D3DResourceFactory.nextPowerOfTwo, com.sun.prism.d3d.D3DVramPool.estimateTextureSize и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.impl.PrismSettings.forcePow2, com.sun.prism.d3d.D3DVramPool.instance, com.sun.prism.d3d.D3DResourceFactory.context, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.MediaFrame arg0) {
        // Байткод инструкций: 161
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.MediaFrame.holdFrame, com.sun.prism.MediaFrame.getWidth, com.sun.prism.MediaFrame.getHeight, com.sun.prism.MediaFrame.getEncodedWidth и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.prism.PixelFormat.BYTE_ALPHA, com.sun.prism.Texture$Usage.DYNAMIC, com.sun.prism.d3d.D3DVramPool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRTTWidth(int arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRTTHeight(int arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.prism.d3d.D3DRTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.createRTTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.d3d.D3DRTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3) {
        // Байткод инструкций: 122
        // Строковые константы: "RT Texture allocation while th..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DContext.isLost, java.io.PrintStream.println, com.sun.prism.d3d.D3DResourceFactory.nextPowerOfTwo, com.sun.prism.d3d.D3DPipeline.getInstance и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, com.sun.prism.d3d.D3DResourceFactory.context, java.lang.System.err, com.sun.prism.impl.PrismSettings.forcePow2, com.sun.prism.d3d.D3DVramPool.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Presentable createPresentable(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "SwapChain allocation while the..."
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DContext.isLost, java.io.PrintStream.println, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.PresentableState.getNativeView и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, com.sun.prism.d3d.D3DResourceFactory.context, java.lang.System.err, com.sun.prism.impl.PrismSettings.isVsyncEnabled, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer getBuffer(java.io.InputStream arg0) {
        // Байткод инструкций: 83
        // Строковые константы: "InputStream must be non-null", "Error loading D3D shader objec..."
        // Вызовы методов: java.lang.RuntimeException.<init>, java.io.BufferedInputStream.<init>, java.io.BufferedInputStream.read, java.lang.System.arraycopy, java.io.BufferedInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ps.Shader createShader(java.io.InputStream arg0, java.util.Map arg1, java.util.Map arg2, int arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResourceFactory.getBuffer, com.sun.prism.d3d.D3DShader.init, com.sun.prism.d3d.D3DShader.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ps.Shader createStockShader(java.lang.String arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "Shader name must be non-null", "loadShader"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.security.AccessController.doPrivileged, java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFormatSupported(com.sun.prism.PixelFormat arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int computeMaxTextureSize() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.prism.d3d.D3DContext.getContextHandle, com.sun.prism.d3d.D3DResourceFactory.nGetMaximumTextureSize, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context, com.sun.prism.impl.PrismSettings.verbose, java.lang.System.err, com.sun.prism.impl.PrismSettings.maxTextureSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaximumTextureSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.maxTextureSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void notifyReset() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.LinkedList.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, com.sun.prism.d3d.D3DResource$D3DRecord.isDefaultPool, com.sun.prism.d3d.D3DResource$D3DRecord.markDisposed
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.records
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.d3d.D3DContext.dispose, java.util.LinkedList.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, com.sun.prism.d3d.D3DResource$D3DRecord.markDisposed
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context, com.sun.prism.d3d.D3DResourceFactory.records
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addRecord(com.sun.prism.d3d.D3DResource$D3DRecord arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.LinkedList.add
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.records
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeRecord(com.sun.prism.d3d.D3DResource$D3DRecord arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.LinkedList.remove
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.records
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.PhongMaterial createPhongMaterial() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DPhongMaterial.create
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.MeshView createMeshView(com.sun.prism.Mesh arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DMeshView.create
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Mesh createMesh() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.checkDisposed, com.sun.prism.d3d.D3DMesh.create
        // Доступ к полям: com.sun.prism.d3d.D3DResourceFactory.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static native long nGetContext(int arg0);

    static native boolean nIsDefaultPool(long arg0);

    static native int nTestCooperativeLevel(long arg0);

    static native int nResetDevice(long arg0);

    static native long nCreateTexture(long arg0, int arg1, int arg2, boolean arg3, int arg4, int arg5, int arg6, boolean arg7);

    static native long nCreateSwapChain(long arg0, long arg1, boolean arg2);

    static native int nReleaseResource(long arg0, long arg1);

    static native int nGetMaximumTextureSize(long arg0);

    static native int nGetTextureWidth(long arg0);

    static native int nGetTextureHeight(long arg0);

    static native int nReadPixelsI(long arg0, long arg1, long arg2, java.nio.Buffer arg3, int[] arg4, int arg5, int arg6);

    static native int nReadPixelsB(long arg0, long arg1, long arg2, java.nio.Buffer arg3, byte[] arg4, int arg5, int arg6);

    static native int nUpdateTextureI(long arg0, long arg1, java.nio.IntBuffer arg2, int[] arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10);

    static native int nUpdateTextureF(long arg0, long arg1, java.nio.FloatBuffer arg2, float[] arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10);

    static native int nUpdateTextureB(long arg0, long arg1, java.nio.ByteBuffer arg2, byte[] arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11);

    static native long nGetDevice(long arg0);

    static native long nGetNativeTextureObject(long arg0);

    public com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.createRTTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.createRTTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.createTexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.InputStream lambda$createStockShader$0(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.getResourceAsStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
