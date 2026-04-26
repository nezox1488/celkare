package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGShape3D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class NGShape3D extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.sg.prism.NGPhongMaterial material;
    private javafx.scene.shape.DrawMode drawMode;
    private javafx.scene.shape.CullFace cullFace;
    private boolean materialDirty;
    private boolean drawModeDirty;
    com.sun.javafx.sg.prism.NGTriangleMesh mesh;
    private com.sun.prism.MeshView meshView;

    // ========== МЕТОДЫ ==========

    public NGShape3D() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.materialDirty, com.sun.javafx.sg.prism.NGShape3D.drawModeDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaterial(com.sun.javafx.sg.prism.NGPhongMaterial arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape3D.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.material, com.sun.javafx.sg.prism.NGShape3D.materialDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDrawMode(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape3D.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.drawMode, com.sun.javafx.sg.prism.NGShape3D.drawModeDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCullFace(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape3D.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.cullFace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void invalidate() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape3D.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.meshView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderMeshView(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 366
        // Вызовы методов: com.sun.prism.Graphics.setup3DRendering, com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.isDisposed, com.sun.prism.MeshView.isValid, com.sun.prism.MeshView.dispose и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.meshView, com.sun.javafx.sg.prism.NGShape3D.mesh, com.sun.javafx.sg.prism.NGShape3D.drawModeDirty, com.sun.javafx.sg.prism.NGShape3D.materialDirty, com.sun.javafx.sg.prism.NGShape3D.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMesh(com.sun.javafx.sg.prism.NGTriangleMesh arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGShape3D.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape3D.mesh, com.sun.javafx.sg.prism.NGShape3D.meshView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.application.Platform.isSupported, com.sun.javafx.sg.prism.NGShape3D.renderMeshView
        // Доступ к полям: javafx.application.ConditionalFeature.SCENE3D, com.sun.javafx.sg.prism.NGShape3D.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isShape3D() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void release() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
