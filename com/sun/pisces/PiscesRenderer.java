package com.sun.pisces;

// Декомпилировано с демаппингом из: com/sun/pisces/PiscesRenderer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PiscesRenderer {

    // ========== ПОЛЯ ==========
    public static final int ARC_OPEN = 0;
    public static final int ARC_CHORD = 1;
    public static final int ARC_PIE = 2;
    private long nativePtr;
    private com.sun.pisces.AbstractSurface surface;

    // ========== МЕТОДЫ ==========

    public PiscesRenderer(com.sun.pisces.AbstractSurface arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.sun.pisces.PiscesRenderer.initialize, com.sun.pisces.PiscesRenderer$PiscesRendererDisposerRecord.<init>, com.sun.prism.impl.Disposer.addRecord
        // Доступ к полям: com.sun.pisces.PiscesRenderer.nativePtr, com.sun.pisces.PiscesRenderer.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void initialize();

    public void setColor(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 23
        // Строковые константы: "RED", "GREEN", "BLUE" и еще 1
        // Вызовы методов: com.sun.pisces.PiscesRenderer.checkColorRange, com.sun.pisces.PiscesRenderer.setColorImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setColorImpl(int arg0, int arg1, int arg2, int arg3);

    private void checkColorRange(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setColor(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.pisces.PiscesRenderer.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCompositeRule(int arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Invalid value for Composite-Ru..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.pisces.PiscesRenderer.setCompositeRuleImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setCompositeRuleImpl(int arg0);

    private native void setLinearGradientImpl(int arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, com.sun.pisces.Transform6 arg6);

    public void setLinearGradient(int arg0, int arg1, int arg2, int arg3, int[] arg4, int[] arg5, int arg6, com.sun.pisces.Transform6 arg7) {
        // Байткод инструкций: 32
        // Числовые константы: 65536, 65536
        // Вызовы методов: com.sun.pisces.GradientColorMap.<init>, com.sun.pisces.Transform6.<init>, com.sun.pisces.PiscesRenderer.setLinearGradientImpl
        // Доступ к полям: com.sun.pisces.GradientColorMap.colors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLinearGradient(int arg0, int arg1, int arg2, int arg3, com.sun.pisces.GradientColorMap arg4, com.sun.pisces.Transform6 arg5) {
        // Байткод инструкций: 26
        // Числовые константы: 65536, 65536
        // Вызовы методов: com.sun.pisces.Transform6.<init>, com.sun.pisces.PiscesRenderer.setLinearGradientImpl
        // Доступ к полям: com.sun.pisces.GradientColorMap.colors, com.sun.pisces.GradientColorMap.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLinearGradient(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 43
        // Числовые константы: 65536, 65536, 65536
        // Вызовы методов: com.sun.pisces.Transform6.<init>, com.sun.pisces.PiscesRenderer.setLinearGradient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setRadialGradientImpl(int arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5, int arg6, com.sun.pisces.Transform6 arg7);

    public void setRadialGradient(int arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5, int[] arg6, int arg7, com.sun.pisces.Transform6 arg8) {
        // Байткод инструкций: 33
        // Числовые константы: 65536, 65536
        // Вызовы методов: com.sun.pisces.GradientColorMap.<init>, com.sun.pisces.Transform6.<init>, com.sun.pisces.PiscesRenderer.setRadialGradientImpl
        // Доступ к полям: com.sun.pisces.GradientColorMap.colors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRadialGradient(int arg0, int arg1, int arg2, int arg3, int arg4, com.sun.pisces.GradientColorMap arg5, com.sun.pisces.Transform6 arg6) {
        // Байткод инструкций: 27
        // Числовые константы: 65536, 65536
        // Вызовы методов: com.sun.pisces.Transform6.<init>, com.sun.pisces.PiscesRenderer.setRadialGradientImpl
        // Доступ к полям: com.sun.pisces.GradientColorMap.colors, com.sun.pisces.GradientColorMap.cycleMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTexture(int arg0, int[] arg1, int arg2, int arg3, int arg4, com.sun.pisces.Transform6 arg5, boolean arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.pisces.PiscesRenderer.inputImageCheck, com.sun.pisces.PiscesRenderer.setTextureImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setTextureImpl(int arg0, int[] arg1, int arg2, int arg3, int arg4, com.sun.pisces.Transform6 arg5, boolean arg6, boolean arg7, boolean arg8);

    public void setClip(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Math.max, com.sun.pisces.AbstractSurface.getWidth, java.lang.Math.min, com.sun.pisces.AbstractSurface.getHeight, com.sun.pisces.PiscesRenderer.setClipImpl
        // Доступ к полям: com.sun.pisces.PiscesRenderer.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setClipImpl(int arg0, int arg1, int arg2, int arg3);

    public void resetClip() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.pisces.AbstractSurface.getWidth, com.sun.pisces.AbstractSurface.getHeight, com.sun.pisces.PiscesRenderer.setClipImpl
        // Доступ к полям: com.sun.pisces.PiscesRenderer.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearRect(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Math.max, com.sun.pisces.AbstractSurface.getWidth, java.lang.Math.min, com.sun.pisces.AbstractSurface.getHeight, com.sun.pisces.PiscesRenderer.clearRectImpl
        // Доступ к полям: com.sun.pisces.PiscesRenderer.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void clearRectImpl(int arg0, int arg1, int arg2, int arg3);

    public void fillRect(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Math.max, com.sun.pisces.AbstractSurface.getWidth, java.lang.Math.min, com.sun.pisces.AbstractSurface.getHeight, com.sun.pisces.PiscesRenderer.fillRectImpl
        // Доступ к полям: com.sun.pisces.PiscesRenderer.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void fillRectImpl(int arg0, int arg1, int arg2, int arg3);

    public void emitAndClearAlphaRow(byte[] arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.pisces.PiscesRenderer.emitAndClearAlphaRow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void emitAndClearAlphaRow(byte[] arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 27
        // Строковые константы: "rendering range exceeds length..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.pisces.PiscesRenderer.emitAndClearAlphaRowImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void emitAndClearAlphaRowImpl(byte[] arg0, int[] arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public void fillAlphaMask(byte[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 26
        // Строковые константы: "Mask is NULL"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.pisces.PiscesRenderer.inputImageCheck, com.sun.pisces.PiscesRenderer.fillAlphaMaskImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void fillAlphaMaskImpl(byte[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public void setLCDGammaCorrection(float arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Gamma must be greater than zer..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.pisces.PiscesRenderer.setLCDGammaCorrectionImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void setLCDGammaCorrectionImpl(float arg0);

    public void fillLCDAlphaMask(byte[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 26
        // Строковые константы: "Mask is NULL"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.pisces.PiscesRenderer.inputImageCheck, com.sun.pisces.PiscesRenderer.fillLCDAlphaMaskImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void fillLCDAlphaMaskImpl(byte[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6);

    public void drawImage(int arg0, int arg1, int[] arg2, int arg3, int arg4, int arg5, int arg6, com.sun.pisces.Transform6 arg7, boolean arg8, boolean arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, int arg18, int arg19, int arg20, int arg21, boolean arg22) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.pisces.PiscesRenderer.inputImageCheck, com.sun.pisces.PiscesRenderer.drawImageImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private native void drawImageImpl(int arg0, int arg1, int[] arg2, int arg3, int arg4, int arg5, int arg6, com.sun.pisces.Transform6 arg7, boolean arg8, boolean arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, int arg18, int arg19, int arg20, int arg21, boolean arg22);

    private void inputImageCheck(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 78
        // Строковые константы: "WIDTH must be positive", "HEIGHT must be positive", "OFFSET must be positive" и еще 4
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Integer.numberOfLeadingZeros и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native void disposeNative(long arg0);

}
