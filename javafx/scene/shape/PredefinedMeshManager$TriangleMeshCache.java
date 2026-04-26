package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/PredefinedMeshManager$TriangleMeshCache.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PredefinedMeshManager$TriangleMeshCache {

    // ========== ПОЛЯ ==========
    java.util.Map cache;

    // ========== МЕТОДЫ ==========

    private PredefinedMeshManager$TriangleMeshCache() {
        // Байткод инструкций: 10
        // Числовые константы: 0.75
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.shape.TriangleMesh get(javafx.scene.shape.Shape3D$Key arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cleanCache, java.util.Map.containsKey, java.util.Map.get, java.lang.ref.SoftReference.get
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void put(javafx.scene.shape.Shape3D$Key arg0, javafx.scene.shape.TriangleMesh arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cleanCache, java.lang.ref.SoftReference.<init>, java.util.Map.put
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cleanCache() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.values, java.util.Collection.removeIf
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int size() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cleanCache, java.util.Map.size
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void printStats(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.size, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invalidateMesh(javafx.scene.shape.Shape3D$Key arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, java.lang.ref.SoftReference.get, javafx.scene.shape.TriangleMesh.decRef, javafx.scene.shape.TriangleMesh.getRefCount
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$cleanCache$0(java.lang.ref.SoftReference arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.ref.SoftReference.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
