package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGLightBase.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGLightBase extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    private com.sun.prism.paint.Color color;
    private boolean lightOn;
    private com.sun.javafx.geom.transform.Affine3D worldTransform;
    java.util.List scopedNodes;
    java.util.List excludedNodes;

    // ========== МЕТОДЫ ==========

    protected NGLightBase() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>, java.util.List.of
        // Доступ к полям: com.sun.prism.paint.Color.WHITE, com.sun.javafx.sg.prism.NGLightBase.color, com.sun.javafx.sg.prism.NGLightBase.lightOn, com.sun.javafx.sg.prism.NGLightBase.scopedNodes, com.sun.javafx.sg.prism.NGLightBase.excludedNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransformMatrix(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.setTransformMatrix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doRender(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.paint.Color getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColor(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.paint.Color.equals, com.sun.javafx.sg.prism.NGLightBase.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isLightOn() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.lightOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setLightOn(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.sg.prism.NGLightBase.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.lightOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.Affine3D getWorldTransform() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.worldTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWorldTransform(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.worldTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setScope(java.util.List arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.equals, com.sun.javafx.sg.prism.NGLightBase.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.scopedNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setExclusionScope(java.util.List arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.equals, com.sun.javafx.sg.prism.NGLightBase.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.excludedNodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean affects(com.sun.javafx.sg.prism.NGShape3D arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.util.List.isEmpty, java.util.List.contains, com.sun.javafx.sg.prism.NGShape3D.getParent, com.sun.javafx.sg.prism.NGNode.getParent и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGLightBase.lightOn, com.sun.javafx.sg.prism.NGLightBase.scopedNodes, com.sun.javafx.sg.prism.NGLightBase.excludedNodes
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
