package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DContext extends com.sun.prism.impl.ps.BaseShaderContext {

    // ========== ПОЛЯ ==========
    public static final int D3DERR_DEVICEREMOVED = -2005530512;
    public static final int D3DERR_DEVICENOTRESET = -2005530519;
    public static final int D3DERR_DEVICELOST = -2005530520;
    public static final int E_FAIL = -2147467259;
    public static final int D3DERR_OUTOFVIDEOMEMORY = -2005532292;
    public static final int D3D_OK = 0;
    public static final int D3DCOMPMODE_CLEAR = 0;
    public static final int D3DCOMPMODE_SRC = 1;
    public static final int D3DCOMPMODE_SRCOVER = 2;
    public static final int D3DCOMPMODE_DSTOUT = 3;
    public static final int D3DCOMPMODE_ADD = 4;
    public static final int D3DTADDRESS_NOP = 0;
    public static final int D3DTADDRESS_WRAP = 1;
    public static final int D3DTADDRESS_MIRROR = 2;
    public static final int D3DTADDRESS_CLAMP = 3;
    public static final int D3DTADDRESS_BORDER = 4;
    public static final int CULL_BACK = 110;
    public static final int CULL_FRONT = 111;
    public static final int CULL_NONE = 112;
    private static com.sun.javafx.geom.transform.GeneralTransform3D scratchTx;
    private static final com.sun.javafx.geom.transform.Affine3D scratchAffine3DTx;
    private static double[] tempAdjustClipSpaceMat;
    private com.sun.prism.impl.ps.BaseShaderContext$State state;
    private boolean isLost;
    private final long pContext;
    private com.sun.javafx.geom.Vec3d cameraPos;
    private com.sun.javafx.geom.transform.GeneralTransform3D projViewTx;
    private int targetWidth;
    private int targetHeight;
    private final com.sun.prism.d3d.D3DResourceFactory factory;
    public static final int NUM_QUADS;

    // ========== МЕТОДЫ ==========

    public static boolean FAILED(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    D3DContext(long arg0, com.sun.glass.ui.Screen arg1, com.sun.prism.d3d.D3DResourceFactory arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderContext.<init>, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DContext.NUM_QUADS, com.sun.prism.d3d.D3DContext.isLost, com.sun.prism.d3d.D3DContext.cameraPos, com.sun.prism.d3d.D3DContext.projViewTx, com.sun.prism.d3d.D3DContext.targetWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.d3d.D3DResourceFactory getResourceFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DContext.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void initState() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.d3d.D3DContext.init, com.sun.prism.impl.ps.BaseShaderContext$State.<init>, com.sun.prism.d3d.D3DContext.nSetBlendEnabled, com.sun.prism.d3d.D3DContext.validate, com.sun.prism.d3d.D3DContext.nSetDeviceParametersFor2D
        // Доступ к полям: com.sun.prism.d3d.D3DContext.state, com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getContextHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    boolean isLost() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DContext.isLost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void validate(int arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Stack trace"
        // Вызовы методов: com.sun.prism.d3d.D3DContext.FAILED, com.sun.prism.d3d.D3DContext.hResultToString, java.io.PrintStream.println, java.lang.Exception.<init>, java.lang.Exception.printStackTrace
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setLost() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.d3d.D3DContext.isLost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean testLostStateAndReset() {
        // Байткод инструкций: 110
        // Строковые константы: "D3DContext::testLostStateAndRe...", "D3D_OK", "D3DERR_DEVICELOST" и еще 4
        // Числовые константы: -2005530520, -2005530519, -2005530512
        // Вызовы методов: com.sun.prism.d3d.D3DContext.isDisposed, com.sun.prism.d3d.D3DResourceFactory.nTestCooperativeLevel, com.sun.prism.d3d.D3DContext.FAILED, java.io.PrintStream.print, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext, com.sun.prism.impl.PrismSettings.verbose, java.lang.System.err, com.sun.prism.d3d.D3DContext.factory, com.sun.prism.d3d.D3DContext.isLost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean validatePresent(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: -2005530520, -2005530519
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setLost, com.sun.prism.d3d.D3DContext.validate, com.sun.prism.d3d.D3DContext.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.d3d.D3DContext.disposeLCDBuffer, com.sun.prism.impl.ps.BaseShaderContext.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DContext.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.transform.GeneralTransform3D adjustClipSpace(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 58
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.get, com.sun.javafx.geom.transform.GeneralTransform3D.set и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DContext.tempAdjustClipSpaceMat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.prism.impl.ps.BaseShaderContext$State updateRenderTarget(com.sun.prism.RenderTarget arg0, com.sun.javafx.sg.prism.NGCamera arg1, boolean arg2) {
        // Байткод инструкций: 178
        // Вызовы методов: com.sun.prism.d3d.D3DContext.checkDisposed, com.sun.prism.d3d.D3DRenderTarget.getResourceHandle, com.sun.prism.RenderTarget.isMSAA, com.sun.prism.d3d.D3DContext.nSetRenderTarget, com.sun.prism.d3d.D3DContext.validate и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext, com.sun.prism.d3d.D3DContext.state, com.sun.prism.d3d.D3DContext.targetWidth, com.sun.prism.d3d.D3DContext.targetHeight, com.sun.prism.d3d.D3DContext.projViewTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updateTexture(int arg0, com.sun.prism.Texture arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.getNativeSourceHandle, com.sun.prism.Texture.getLinearFiltering, com.sun.prism.Texture.getWrapMode, com.sun.prism.Texture$WrapMode.ordinal, java.lang.InternalError.<init> и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DContext$1.$SwitchMap$com$sun$prism$Texture$WrapMode, com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateShaderTransform(com.sun.prism.ps.Shader arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 120
        // Вызовы методов: com.sun.prism.d3d.D3DContext.getPerspectiveTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.GeneralTransform3D.isIdentity, com.sun.prism.d3d.D3DContext.nResetTransform, com.sun.javafx.geom.transform.BaseTransform.getMxx и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.d3d.D3DContext.pContext, com.sun.prism.d3d.D3DContext.scratchTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateWorldTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.prism.d3d.D3DContext.nSetWorldTransformToIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateClipRect(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.geom.Rectangle.isEmpty, com.sun.prism.d3d.D3DContext.nResetClipRect, com.sun.prism.d3d.D3DContext.nSetClipRect, com.sun.prism.d3d.D3DContext.validate
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateCompositeMode(com.sun.prism.CompositeMode arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.prism.CompositeMode.ordinal, java.lang.InternalError.<init>, com.sun.prism.d3d.D3DContext.nSetBlendEnabled, com.sun.prism.d3d.D3DContext.validate
        // Доступ к полям: com.sun.prism.d3d.D3DContext$1.$SwitchMap$com$sun$prism$CompositeMode, com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.d3d.D3DFrameStats getFrameStats(boolean arg0, com.sun.prism.d3d.D3DFrameStats arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.prism.d3d.D3DFrameStats.<init>, com.sun.prism.d3d.D3DContext.nGetFrameStats
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native int nSetRenderTarget(long arg0, long arg1, boolean arg2, boolean arg3);

    private static native int nSetTexture(long arg0, long arg1, int arg2, boolean arg3, int arg4);

    private static native int nResetTransform(long arg0);

    private static native int nSetTransform(long arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16);

    private static native void nSetWorldTransformToIdentity(long arg0);

    private static native void nSetWorldTransform(long arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16);

    private static native int nSetCameraPosition(long arg0, double arg1, double arg2, double arg3);

    private static native int nSetProjViewMatrix(long arg0, boolean arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16, double arg17);

    private static native int nResetClipRect(long arg0);

    private static native int nSetClipRect(long arg0, int arg1, int arg2, int arg3, int arg4);

    private static native int nSetBlendEnabled(long arg0, int arg1);

    private static native int nSetDeviceParametersFor2D(long arg0);

    private static native int nSetDeviceParametersFor3D(long arg0);

    private static native long nCreateD3DMesh(long arg0);

    private static native void nReleaseD3DMesh(long arg0, long arg1);

    private static native boolean nBuildNativeGeometryShort(long arg0, long arg1, float[] arg2, int arg3, short[] arg4, int arg5);

    private static native boolean nBuildNativeGeometryInt(long arg0, long arg1, float[] arg2, int arg3, int[] arg4, int arg5);

    private static native long nCreateD3DPhongMaterial(long arg0);

    private static native void nReleaseD3DPhongMaterial(long arg0, long arg1);

    private static native void nSetDiffuseColor(long arg0, long arg1, float arg2, float arg3, float arg4, float arg5);

    private static native void nSetSpecularColor(long arg0, long arg1, boolean arg2, float arg3, float arg4, float arg5, float arg6);

    private static native void nSetMap(long arg0, long arg1, int arg2, long arg3);

    private static native long nCreateD3DMeshView(long arg0, long arg1);

    private static native void nReleaseD3DMeshView(long arg0, long arg1);

    private static native void nSetCullingMode(long arg0, long arg1, int arg2);

    private static native void nSetMaterial(long arg0, long arg1, long arg2);

    private static native void nSetWireframe(long arg0, long arg1, boolean arg2);

    private static native void nSetAmbientLight(long arg0, long arg1, float arg2, float arg3, float arg4);

    private static native void nSetLight(long arg0, long arg1, int arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18, float arg19);

    private static native void nRenderMeshView(long arg0, long arg1);

    private static native int nDrawIndexedQuads(long arg0, float[] arg1, byte[] arg2, int arg3);

    private static native void nBlit(long arg0, long arg1, long arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10);

    private static native boolean nGetFrameStats(long arg0, com.sun.prism.d3d.D3DFrameStats arg1, boolean arg2);

    private static native boolean nIsRTTVolatile(long arg0);

    public boolean isRTTVolatile() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.checkDisposed, com.sun.prism.d3d.D3DContext.nIsRTTVolatile
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String hResultToString(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "D3DERR_DEVICENOTRESET", "D3DERR_DEVICELOST", "D3DERR_OUTOFVIDEOMEMORY" и еще 2
        // Вызовы методов: java.lang.Long.toHexString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDeviceParametersFor2D() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.checkDisposed, com.sun.prism.d3d.D3DContext.nSetDeviceParametersFor2D
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setDeviceParametersFor3D() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.checkDisposed, com.sun.prism.d3d.D3DContext.nSetDeviceParametersFor3D
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long createD3DMesh() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.checkDisposed, com.sun.prism.d3d.D3DContext.nCreateD3DMesh
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void releaseD3DMesh(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nReleaseD3DMesh
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean buildNativeGeometry(long arg0, float[] arg1, int arg2, short[] arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nBuildNativeGeometryShort
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean buildNativeGeometry(long arg0, float[] arg1, int arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nBuildNativeGeometryInt
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    long createD3DPhongMaterial() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nCreateD3DPhongMaterial
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void releaseD3DPhongMaterial(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nReleaseD3DPhongMaterial
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setDiffuseColor(long arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetDiffuseColor
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setSpecularColor(long arg0, boolean arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetSpecularColor
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setMap(long arg0, int arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetMap
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long createD3DMeshView(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nCreateD3DMeshView
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    void releaseD3DMeshView(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nReleaseD3DMeshView
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setCullingMode(long arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.prism.d3d.D3DContext.nSetCullingMode
        // Доступ к полям: com.sun.prism.MeshView.CULL_NONE, com.sun.prism.MeshView.CULL_BACK, com.sun.prism.MeshView.CULL_FRONT, com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setMaterial(long arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetMaterial
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setWireframe(long arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetWireframe
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setAmbientLight(long arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetAmbientLight
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setLight(long arg0, int arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17, float arg18) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nSetLight
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderQuads(float[] arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.nDrawIndexedQuads, com.sun.prism.d3d.D3DContext.validate
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void renderMeshView(long arg0, com.sun.prism.Graphics arg1) {
        // Байткод инструкций: 145
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.set, com.sun.prism.Graphics.getPixelScaleFactorX, com.sun.prism.Graphics.getPixelScaleFactorY, com.sun.javafx.geom.transform.GeneralTransform3D.scale, com.sun.prism.Graphics.isDepthTest и другие...
        // Доступ к полям: com.sun.prism.d3d.D3DContext.scratchTx, com.sun.prism.d3d.D3DContext.projViewTx, com.sun.prism.d3d.D3DContext.pContext, com.sun.prism.d3d.D3DContext.cameraPos, com.sun.javafx.geom.Vec3d.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void blit(com.sun.prism.RTTexture arg0, com.sun.prism.RTTexture arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.prism.d3d.D3DTexture.getNativeSourceHandle, com.sun.prism.d3d.D3DContext.nBlit
        // Доступ к полям: com.sun.prism.d3d.D3DContext.pContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.ResourceFactory getResourceFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.d3d.D3DContext.getResourceFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
