package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCanvas$RenderBuf.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class NGCanvas$RenderBuf {

    // ========== ПОЛЯ ==========
    final com.sun.javafx.sg.prism.NGCanvas$InitType init_type;
    com.sun.prism.RTTexture tex;
    com.sun.prism.Graphics field16;
    com.sun.javafx.sg.prism.NGCanvas$EffectInput input;
    private com.sun.javafx.sg.prism.NGCanvas$PixelData savedPixelData;

    // ========== МЕТОДЫ ==========

    public NGCanvas$RenderBuf(com.sun.javafx.sg.prism.NGCanvas$InitType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.savedPixelData, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.init_type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.g, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean validate(com.sun.prism.Graphics arg0, int arg1, int arg2) {
        // Байткод инструкций: 215
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.prism.RTTexture.lock, com.sun.prism.RTTexture.isSurfaceLost, com.sun.prism.GraphicsPipeline.getDefaultResourceFactory и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.g, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.input, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.init_type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void save(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.RTTexture.isVolatile, com.sun.javafx.sg.prism.NGCanvas$PixelData.<init>, com.sun.javafx.sg.prism.NGCanvas$PixelData.save
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.savedPixelData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
