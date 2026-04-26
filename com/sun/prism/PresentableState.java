package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/PresentableState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PresentableState {

    // ========== ПОЛЯ ==========
    protected com.sun.glass.ui.Window window;
    protected com.sun.glass.ui.View view;
    protected int nativeFrameBuffer;
    protected int windowX;
    protected int windowY;
    protected float windowAlpha;
    protected long nativeWindowHandle;
    protected long nativeView;
    protected int viewWidth;
    protected int viewHeight;
    protected float renderScaleX;
    protected float renderScaleY;
    protected int renderWidth;
    protected int renderHeight;
    protected float outputScaleX;
    protected float outputScaleY;
    protected int outputWidth;
    protected int outputHeight;
    protected int screenHeight;
    protected int screenWidth;
    protected boolean isWindowVisible;
    protected boolean isWindowMinimized;
    protected static final boolean hasWindowManager;
    protected boolean isClosed;
    protected final int pixelFormat;

    // ========== МЕТОДЫ ==========

    public PresentableState() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Pixels.getNativeFormat
        // Доступ к полям: com.sun.prism.PresentableState.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWindowX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.windowX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWindowY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.windowY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.viewWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.viewHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRenderWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.renderWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRenderHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.renderHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOutputWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.outputWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOutputHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.outputHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getRenderScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getRenderScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOutputScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.windowAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public long getNativeWindow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.nativeWindowHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getNativeView() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.nativeView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getScreenHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.screenHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getScreenWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.screenWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isViewClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.isClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWindowMinimized() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.isWindowMinimized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWindowVisible() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.isWindowVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasWindowManager() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.PresentableState.hasWindowManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.glass.ui.Window getWindow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isMSAA() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.glass.ui.View getView() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNativeFrameBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PresentableState.nativeFrameBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void lock() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.View.lock, com.sun.glass.ui.View.getNativeFrameBuffer
        // Доступ к полям: com.sun.prism.PresentableState.view, com.sun.prism.PresentableState.nativeFrameBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unlock() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.View.unlock
        // Доступ к полям: com.sun.prism.PresentableState.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void uploadPixels(com.sun.prism.PixelSource arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.PixelSource.getLatestPixels, com.sun.glass.ui.View.uploadPixels, com.sun.prism.PixelSource.doneWithPixels
        // Доступ к полям: com.sun.prism.PresentableState.view
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int scale(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Math.ceil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void update(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 101
        // Вызовы методов: com.sun.prism.PresentableState.scale и другие...
        // Доступ к полям: com.sun.prism.PresentableState.renderScaleX, com.sun.prism.PresentableState.renderScaleY, com.sun.prism.PresentableState.outputScaleX, com.sun.prism.PresentableState.outputScaleY, com.sun.prism.PresentableState.viewWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update() {
        // Байткод инструкций: 121
        // Числовые константы: -1, -1
        // Вызовы методов: com.sun.glass.ui.View.getWidth, com.sun.glass.ui.View.getHeight, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.getX, com.sun.glass.ui.Window.getY и другие...
        // Доступ к полям: com.sun.prism.PresentableState.view, com.sun.prism.PresentableState.viewWidth, com.sun.prism.PresentableState.viewHeight, com.sun.prism.PresentableState.window, com.sun.prism.PresentableState.windowX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
