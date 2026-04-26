package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DMeshView.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class D3DMeshView extends com.sun.prism.impl.BaseMeshView {

    // ========== ПОЛЯ ==========
    static int count;
    private final com.sun.prism.d3d.D3DContext context;
    private final long nativeHandle;
    private final com.sun.prism.d3d.D3DMesh mesh;
    private com.sun.prism.d3d.D3DPhongMaterial material;

    // ========== МЕТОДЫ ==========

    private D3DMeshView(com.sun.prism.d3d.D3DContext arg0, long arg1, com.sun.prism.d3d.D3DMesh arg2, com.sun.prism.impl.Disposer$Record arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.impl.BaseMeshView.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.mesh, com.sun.prism.d3d.D3DMeshView.nativeHandle, com.sun.prism.d3d.D3DMeshView.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.d3d.D3DMeshView create(com.sun.prism.d3d.D3DContext arg0, com.sun.prism.d3d.D3DMesh arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.d3d.D3DMesh.getNativeHandle, com.sun.prism.d3d.D3DContext.createD3DMeshView, com.sun.prism.d3d.D3DMeshView$D3DMeshViewDisposerRecord.<init>, com.sun.prism.d3d.D3DMeshView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCullingMode(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setCullingMode
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaterial(com.sun.prism.Material arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.d3d.D3DPhongMaterial.getNativeHandle, com.sun.prism.d3d.D3DContext.setMaterial
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.nativeHandle, com.sun.prism.d3d.D3DMeshView.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWireframe(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setWireframe
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmbientLight(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setAmbientLight
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLight(int arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.prism.d3d.D3DContext.setLight
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void render(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.d3d.D3DPhongMaterial.lockTextureMaps, com.sun.prism.d3d.D3DContext.renderMeshView, com.sun.prism.d3d.D3DPhongMaterial.unlockTextureMaps
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.material, com.sun.prism.d3d.D3DMeshView.context, com.sun.prism.d3d.D3DMeshView.nativeHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DContext.isDisposed
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.impl.Disposer$Record.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.material, com.sun.prism.d3d.D3DMeshView.disposerRecord, com.sun.prism.d3d.D3DMeshView.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCount() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.d3d.D3DMeshView.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
