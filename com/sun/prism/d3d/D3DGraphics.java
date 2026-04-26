package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DGraphics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DGraphics extends com.sun.prism.impl.ps.BaseShaderGraphics implements com.sun.prism.d3d.D3DContextSource {

    // ========== ПОЛЯ ==========
    private com.sun.prism.d3d.D3DContext context;

    // ========== МЕТОДЫ ==========

    private D3DGraphics(com.sun.prism.d3d.D3DContext arg0, com.sun.prism.RenderTarget arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPaintShaderTransform(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -0.5, -0.5
        // Вызовы методов: com.sun.prism.impl.ps.BaseShaderGraphics.getPaintShaderTransform, com.sun.javafx.geom.transform.Affine3D.preTranslate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.Graphics create(com.sun.prism.RenderTarget arg0, com.sun.prism.d3d.D3DContext arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "Create graphics while the devi..."
        // Вызовы методов: com.sun.prism.d3d.D3DRenderTarget.getResourceHandle, com.sun.prism.d3d.D3DContext.isLost, java.io.PrintStream.println, com.sun.prism.d3d.D3DGraphics.<init>
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clearQuad(float arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setRenderTarget, com.sun.prism.d3d.D3DContext.flushVertexBuffer, com.sun.prism.d3d.D3DGraphics.getCompositeMode, com.sun.prism.d3d.D3DGraphics.setCompositeMode, com.sun.prism.d3d.D3DGraphics.getPaint
        // Доступ к полям: com.sun.prism.d3d.D3DGraphics.context, com.sun.prism.CompositeMode.CLEAR, com.sun.prism.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear(com.sun.prism.paint.Color arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.d3d.D3DContext.validateClearOp, com.sun.prism.d3d.D3DGraphics.getRenderTarget, com.sun.prism.paint.Color.isOpaque, com.sun.prism.RenderTarget.setOpaque, com.sun.prism.d3d.D3DContext.getContextHandle
        // Доступ к полям: com.sun.prism.d3d.D3DGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sync() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.d3d.D3DContext.flushVertexBuffer
        // Доступ к полям: com.sun.prism.d3d.D3DGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.d3d.D3DContext getContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DGraphics.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native int nClear(long arg0, int arg1, boolean arg2, boolean arg3);

}
