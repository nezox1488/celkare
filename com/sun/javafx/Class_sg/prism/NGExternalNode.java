package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGExternalNode.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGExternalNode extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private com.sun.prism.Texture dsttexture;
    private com.sun.javafx.sg.prism.NGExternalNode$BufferData bufferData;
    private final java.util.concurrent.atomic.AtomicReference renderData;
    private com.sun.javafx.sg.prism.NGExternalNode$RenderData field135;
    private volatile java.util.concurrent.locks.ReentrantLock bufferLock;

    // ========== МЕТОДЫ ==========

    public NGExternalNode() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>, java.util.concurrent.atomic.AtomicReference.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.renderData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 214
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.getAndSet, com.sun.prism.Texture.lock, com.sun.prism.Texture.isSurfaceLost, com.sun.prism.Texture.getContentWidth, com.sun.prism.Texture.getContentHeight и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.renderData, com.sun.javafx.sg.prism.NGExternalNode.rd, com.sun.javafx.sg.prism.NGExternalNode$RenderData.bdata, com.sun.javafx.sg.prism.NGExternalNode$BufferData.srcbounds, com.sun.javafx.geom.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.Texture createTexture(com.sun.prism.Graphics arg0, com.sun.javafx.sg.prism.NGExternalNode$RenderData arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "NGExternalNode: failed to crea..."
        // Вызовы методов: com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.isDisposed, com.sun.prism.ResourceFactory.createTexture, com.sun.prism.Texture.contentsUseful, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.Texture$Usage.DYNAMIC, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED, com.sun.javafx.sg.prism.NGExternalNode$RenderData.bdata, com.sun.javafx.sg.prism.NGExternalNode$BufferData.srcbounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLock(java.util.concurrent.locks.ReentrantLock arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.bufferLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setImageBuffer(java.nio.Buffer arg0, int arg1, int arg2, int arg3, int arg4, float arg5, float arg6, int arg7, double arg8, double arg9) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.sg.prism.NGExternalNode$BufferData.<init>, com.sun.javafx.sg.prism.NGExternalNode$RenderData.<init>, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.bufferData, com.sun.javafx.sg.prism.NGExternalNode.renderData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setImageBounds(int arg0, int arg1, int arg2, int arg3, float arg4, float arg5) {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.javafx.sg.prism.NGExternalNode$BufferData.copyWithBounds, java.util.concurrent.atomic.AtomicReference.updateAndGet
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.bufferData, com.sun.javafx.sg.prism.NGExternalNode$BufferData.usrwidth, com.sun.javafx.sg.prism.NGExternalNode$BufferData.usrheight, com.sun.javafx.sg.prism.NGExternalNode.renderData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void repaintDirtyRegion(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.updateAndGet
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.renderData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void markContentDirty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.sg.prism.NGExternalNode.visualsChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.javafx.sg.prism.NGExternalNode$RenderData lambda$repaintDirtyRegion$1(int arg0, int arg1, int arg2, int arg3, com.sun.javafx.sg.prism.NGExternalNode$RenderData arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.sg.prism.NGExternalNode$RenderData.copyAddDirtyRect, com.sun.javafx.sg.prism.NGExternalNode$RenderData.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode.bufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGExternalNode$RenderData lambda$setImageBounds$0(int arg0, int arg1, int arg2, int arg3, boolean arg4, com.sun.javafx.sg.prism.NGExternalNode$RenderData arg5) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.sg.prism.NGExternalNode$RenderData.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGExternalNode$RenderData.clearTarget, com.sun.javafx.sg.prism.NGExternalNode.bufferData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
