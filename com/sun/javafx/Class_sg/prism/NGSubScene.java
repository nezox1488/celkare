package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGSubScene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGSubScene extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private float slWidth;
    private float slHeight;
    private double lastScaledW;
    private double lastScaledH;
    private com.sun.prism.RTTexture rtt;
    private com.sun.prism.RTTexture resolveRTT;
    private com.sun.javafx.sg.prism.NGNode root;
    private boolean renderSG;
    private final boolean depthBuffer;
    private final boolean msaa;
    private com.sun.prism.paint.Paint fillPaint;
    private com.sun.javafx.sg.prism.NGCamera camera;
    private com.sun.javafx.sg.prism.NGLightBase[] lights;
    private boolean isOpaque;
    static final double THRESHOLD = 0.00390625;

    // ========== МЕТОДЫ ==========

    public NGSubScene(boolean arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.resolveRTT, com.sun.javafx.sg.prism.NGSubScene.root, com.sun.javafx.sg.prism.NGSubScene.renderSG, com.sun.javafx.sg.prism.NGSubScene.isOpaque, com.sun.javafx.sg.prism.NGSubScene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private NGSubScene() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NGSubScene.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRoot(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFillPaint(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCamera(com.sun.javafx.sg.prism.NGCamera arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.INSTANCE, com.sun.javafx.sg.prism.NGSubScene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWidth(float arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.sg.prism.NGSubScene.geometryChanged, com.sun.javafx.sg.prism.NGSubScene.invalidateRTT
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.slWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeight(float arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.sg.prism.NGSubScene.geometryChanged, com.sun.javafx.sg.prism.NGSubScene.invalidateRTT
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.slHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.sg.prism.NGLightBase[] getLights() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLights(com.sun.javafx.sg.prism.NGLightBase[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void markContentDirty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.sg.prism.NGSubScene.visualsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void visualsChanged() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.renderSG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void geometryChanged() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.renderSG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invalidateRTT() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void applyBackgroundFillPaint(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.sun.prism.paint.Color.getAlpha, com.sun.prism.Graphics.clear, com.sun.prism.paint.Paint.isOpaque, com.sun.prism.Graphics.setPaint, com.sun.prism.RTTexture.getContentWidth и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.isOpaque, com.sun.javafx.sg.prism.NGSubScene.fillPaint, com.sun.javafx.sg.prism.NGSubScene.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void renderForcedContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.renderForcedContent
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double hypot(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 418
        // Числовые константы: 0.00390625, 0.00390625, 0.00390625, 0.5, 0.5
        // Вызовы методов: com.sun.prism.Graphics.getTransformNoClone, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMzx, com.sun.javafx.sg.prism.NGSubScene.hypot и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.slWidth, com.sun.javafx.sg.prism.NGSubScene.slHeight, com.sun.javafx.sg.prism.NGSubScene.lastScaledW, com.sun.javafx.sg.prism.NGSubScene.lastScaledH, com.sun.javafx.sg.prism.NGSubScene.rtt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isDirectBlitTransform(com.sun.javafx.geom.transform.BaseTransform arg0, double arg1, double arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.sg.prism.NGCamera getCamera() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGSubScene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
