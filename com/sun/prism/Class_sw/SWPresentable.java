package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWPresentable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class SWPresentable extends com.sun.prism.sw.SWRTTexture implements com.sun.prism.Presentable {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.PresentableState pState;
    private com.sun.glass.ui.Pixels pixels;
    private com.sun.prism.impl.QueuedPixelSource pixelSource;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SWPresentable(com.sun.prism.PresentableState arg0, com.sun.prism.sw.SWResourceFactory arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.PresentableState.getRenderWidth, com.sun.prism.PresentableState.getRenderHeight, com.sun.prism.sw.SWRTTexture.<init>, com.sun.prism.impl.QueuedPixelSource.<init>
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pixelSource, com.sun.prism.sw.SWPresentable.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean lockResources(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.sw.SWPresentable.getPhysicalWidth, com.sun.prism.PresentableState.getRenderWidth, com.sun.prism.sw.SWPresentable.getPhysicalHeight, com.sun.prism.PresentableState.getRenderHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean prepare(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.prism.PresentableState.isViewClosed, com.sun.prism.sw.SWPresentable.getPhysicalWidth, com.sun.prism.sw.SWPresentable.getPhysicalHeight, com.sun.prism.impl.QueuedPixelSource.getUnusedPixels, com.sun.glass.ui.Pixels.getPixels и другие...
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pState, com.sun.prism.sw.SWPresentable.pixelSource, com.sun.prism.sw.SWPresentable.pixels, com.sun.prism.sw.SWPresentable.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean present() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.impl.QueuedPixelSource.enqueuePixels, com.sun.prism.PresentableState.uploadPixels
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pixelSource, com.sun.prism.sw.SWPresentable.pixels, com.sun.prism.sw.SWPresentable.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.getRenderScaleX
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.getRenderScaleY
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getContentWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.getOutputWidth
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.getOutputHeight
        // Доступ к полям: com.sun.prism.sw.SWPresentable.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isMSAA() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.isMSAA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
