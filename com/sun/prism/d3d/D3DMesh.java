package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DMesh.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DMesh extends com.sun.prism.impl.BaseMesh {

    // ========== ПОЛЯ ==========
    static int count;
    private final com.sun.prism.d3d.D3DContext context;
    private final long nativeHandle;

    // ========== МЕТОДЫ ==========

    private D3DMesh(com.sun.prism.d3d.D3DContext arg0, long arg1, com.sun.prism.impl.Disposer$Record arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.impl.BaseMesh.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.context, com.sun.prism.d3d.D3DMesh.nativeHandle, com.sun.prism.d3d.D3DMesh.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.d3d.D3DMesh create(com.sun.prism.d3d.D3DContext arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.d3d.D3DContext.createD3DMesh, com.sun.prism.d3d.D3DMesh$D3DMeshDisposerRecord.<init>, com.sun.prism.d3d.D3DMesh.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    long getNativeHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isValid() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.isDisposed
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.impl.Disposer$Record.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.disposerRecord, com.sun.prism.d3d.D3DMesh.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean buildNativeGeometry(float[] arg0, int arg1, int[] arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.buildNativeGeometry
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.context, com.sun.prism.d3d.D3DMesh.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean buildNativeGeometry(float[] arg0, int arg1, short[] arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.buildNativeGeometry
        // Доступ к полям: com.sun.prism.d3d.D3DMesh.context, com.sun.prism.d3d.D3DMesh.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
