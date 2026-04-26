package com.sun.prism.j2d.print;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/print/J2DPrinterJob$PageInfo.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DPrinterJob$PageInfo {

    // ========== ПОЛЯ ==========
    private javafx.print.PageLayout pageLayout;
    private javafx.scene.Node node;
    private javafx.scene.Parent root;
    private javafx.scene.Node topNode;
    private javafx.scene.Group group;
    private boolean tempGroup;
    private boolean tempScene;
    private boolean sceneInited;

    // ========== МЕТОДЫ ==========

    J2DPrinterJob$PageInfo(javafx.print.PageLayout arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.pageLayout, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.Node getNode() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.initScene
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.print.PageLayout getPageLayout() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.pageLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void initScene() {
        // Байткод инструкций: 93
        // Вызовы методов: javafx.scene.Node.getScene, javafx.scene.Node.getParent, javafx.scene.Group.<init>, javafx.scene.Group.getChildren, javafx.collections.ObservableList.add и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.sceneInited, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.node, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.tempScene, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.group, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.tempGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearScene() {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.Group.getChildren, javafx.collections.ObservableList.removeAll
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.tempGroup, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.group, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.root, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.tempScene, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.topNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
