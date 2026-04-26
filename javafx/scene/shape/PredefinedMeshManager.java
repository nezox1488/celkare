package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/PredefinedMeshManager.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class PredefinedMeshManager {

    // ========== ПОЛЯ ==========
    private static final int INITAL_CAPACITY = 17;
    private static final float LOAD_FACTOR = 0.75;
    private static final javafx.scene.shape.PredefinedMeshManager INSTANCE;
    private javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache boxCache;
    private javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache sphereCache;
    private javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache cylinderCache;

    // ========== МЕТОДЫ ==========

    private PredefinedMeshManager() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.boxCache, javafx.scene.shape.PredefinedMeshManager.sphereCache, javafx.scene.shape.PredefinedMeshManager.cylinderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.scene.shape.PredefinedMeshManager getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized javafx.scene.shape.TriangleMesh getBoxMesh(float arg0, float arg1, float arg2, javafx.scene.shape.Shape3D$Key arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.get, javafx.scene.shape.Box.createMesh, javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.put, javafx.scene.shape.TriangleMesh.incRef
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.boxCache, javafx.scene.shape.PredefinedMeshManager$BoxCacheLoader.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized javafx.scene.shape.TriangleMesh getSphereMesh(float arg0, int arg1, javafx.scene.shape.Shape3D$Key arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.get, javafx.scene.shape.Sphere.createMesh, javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.put, javafx.scene.shape.TriangleMesh.incRef
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.sphereCache, javafx.scene.shape.PredefinedMeshManager$SphereCacheLoader.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized javafx.scene.shape.TriangleMesh getCylinderMesh(float arg0, float arg1, int arg2, javafx.scene.shape.Shape3D$Key arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.get, javafx.scene.shape.Cylinder.createMesh, javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.put, javafx.scene.shape.TriangleMesh.incRef
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.cylinderCache, javafx.scene.shape.PredefinedMeshManager$CylinderCacheLoader.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    synchronized void invalidateBoxMesh(javafx.scene.shape.Shape3D$Key arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.invalidateMesh
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.boxCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void invalidateSphereMesh(javafx.scene.shape.Shape3D$Key arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.invalidateMesh
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.sphereCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void invalidateCylinderMesh(javafx.scene.shape.Shape3D$Key arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.invalidateMesh
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.cylinderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void dispose() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.clear
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.boxCache, javafx.scene.shape.PredefinedMeshManager.sphereCache, javafx.scene.shape.PredefinedMeshManager.cylinderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void printStats() {
        // Байткод инструкций: 25
        // Строковые константы: "BoxCache", "SphereCache", "CylinderCache"
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.printStats
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.boxCache, javafx.scene.shape.PredefinedMeshManager.sphereCache, javafx.scene.shape.PredefinedMeshManager.cylinderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void test_clearCaches() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager.dispose
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int test_getBoxCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.size
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.INSTANCE, javafx.scene.shape.PredefinedMeshManager.boxCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int test_getSphereCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.size
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.INSTANCE, javafx.scene.shape.PredefinedMeshManager.sphereCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int test_getCylinderCacheSize() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.PredefinedMeshManager$TriangleMeshCache.size
        // Доступ к полям: javafx.scene.shape.PredefinedMeshManager.INSTANCE, javafx.scene.shape.PredefinedMeshManager.cylinderCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
