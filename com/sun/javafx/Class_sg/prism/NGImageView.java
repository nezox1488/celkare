package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGImageView.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGImageView extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private com.sun.prism.Image image;
    private com.sun.prism.image.CachingCompoundImage compoundImage;
    private com.sun.prism.image.CompoundCoords compoundCoords;
    private float x;
    private float y;
    private float field54;
    private float field105;
    private com.sun.prism.image.Coords coords;
    private com.sun.prism.image.ViewPort reqviewport;
    private com.sun.prism.image.ViewPort imgviewport;
    private boolean renderable;
    private boolean coordsOK;
    static final int MAX_SIZE_OVERRIDE = 0;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public NGImageView() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.renderable, com.sun.javafx.sg.prism.NGImageView.coordsOK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invalidate() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.NGImageView.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.coordsOK, com.sun.javafx.sg.prism.NGImageView.coords, com.sun.javafx.sg.prism.NGImageView.compoundCoords, com.sun.javafx.sg.prism.NGImageView.imgviewport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setViewport(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.prism.image.ViewPort.<init>, com.sun.javafx.sg.prism.NGImageView.invalidate
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.reqviewport, com.sun.javafx.sg.prism.NGImageView.w, com.sun.javafx.sg.prism.NGImageView.h
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculatePositionAndClipping() {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.Image.getPixelScale, com.sun.prism.image.ViewPort.getScaledVersion, com.sun.prism.image.ViewPort.getClippedCoords и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.renderable, com.sun.javafx.sg.prism.NGImageView.coordsOK, com.sun.javafx.sg.prism.NGImageView.reqviewport, com.sun.javafx.sg.prism.NGImageView.image, com.sun.javafx.sg.prism.NGImageView.imgviewport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doRender(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.sg.prism.NGImageView.calculatePositionAndClipping, com.sun.javafx.sg.prism.NGNode.doRender
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.coordsOK, com.sun.javafx.sg.prism.NGImageView.renderable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int maxSizeWrapper(com.sun.prism.ResourceFactory arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.ResourceFactory.getMaximumTextureSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 128
        // Вызовы методов: com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.Graphics.getResourceFactory, com.sun.javafx.sg.prism.NGImageView.maxSizeWrapper, com.sun.prism.ResourceFactory.getCachedTexture и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.image, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE, com.sun.javafx.sg.prism.NGImageView.coords, com.sun.javafx.sg.prism.NGImageView.x, com.sun.javafx.sg.prism.NGImageView.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setImage(java.lang.Object arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.prism.Image.getPixelScale, com.sun.prism.Image.getHeight, com.sun.prism.Image.getWidth, com.sun.javafx.sg.prism.NGImageView.invalidate и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.image, com.sun.javafx.sg.prism.NGImageView.compoundImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setX(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGImageView.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setY(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGImageView.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSmooth(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean supportsOpaqueRegions() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOpaqueRegion() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, java.lang.AssertionError.<init>, com.sun.javafx.sg.prism.NGNode.hasOpaqueRegion, com.sun.prism.Image.isOpaque
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.$assertionsDisabled, com.sun.javafx.sg.prism.NGImageView.image, com.sun.javafx.sg.prism.NGImageView.w, com.sun.javafx.sg.prism.NGImageView.h
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.javafx.geom.RectBounds computeOpaqueRegion(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.RectBounds.deriveWithNewBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGImageView.x, com.sun.javafx.sg.prism.NGImageView.y, com.sun.javafx.sg.prism.NGImageView.w, com.sun.javafx.sg.prism.NGImageView.h
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
