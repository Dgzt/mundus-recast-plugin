package com.github.dgzt.mundus.plugin.recast.debug;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.utils.Array;
import com.github.dgzt.mundus.plugin.recast.component.NavMeshAsset;
import com.github.dgzt.mundus.plugin.recast.component.RecastNavMeshComponent;
import com.github.jamestkhan.recast.debug.RecastDebugDraw;
import com.mbrlabs.mundus.commons.scene3d.GameObject;
import com.mbrlabs.mundus.commons.scene3d.SceneGraph;
import com.mbrlabs.mundus.commons.scene3d.components.Component;

public class DebugRenderer {

    private final RecastDebugDraw recastDebugDraw;

    private boolean enabled;

    public DebugRenderer(final Camera camera) {
        recastDebugDraw = new RecastDebugDraw(camera);
        enabled = false;
    }

    /**
     * Renders all nav meshes in the scene graph if enabled.
     *
     * @param sceneGraph The scene graph.
     */
    public void render(final SceneGraph sceneGraph) {
        if (!enabled) {
            return;
        }

        render(sceneGraph.getRoot());
    }

    /**
     * Renders path.
     *
     * @param path The path.
     */
    public void render(Array<float[]> path) {
        if (!enabled) {
            return;
        }

        recastDebugDraw.renderPath(path);
    }

    /**
     * Renders all nav meshes in the game object and its children.
     *
     * @param gameObject The game object.
     */
    public void render(final GameObject gameObject) {
        final RecastNavMeshComponent component = gameObject.findComponentByType(Component.Type.NAVMESH);

        if (component != null) {
            render(component);
        }

        if (gameObject.getChildren() != null) {
            for (int i = 0; i < gameObject.getChildren().size; ++i) {
                final GameObject child = gameObject.getChildren().get(i);
                render(child);
            }
        }
    }

    /**
     * Renders all nav meshes in the recast nav mesh component.
     *
     * @param component The recast nav mesh component.
     */
    public void render(final RecastNavMeshComponent component) {
        final Array<NavMeshAsset> navMeshAssets = component.getNavMeshAssets();
        for (int i = 0; i < navMeshAssets.size; ++i) {
            recastDebugDraw.debugDrawNavMeshPolysWithFlags(navMeshAssets.get(i).getNavMeshData().getNavMesh(), 1);
        }
    }

    /**
     * Renders the named nav meshes of the recast nav mesh component.
     *
     * @param component The recast nav mesh component.
     * @param navMeshNames The names of the nav meshes to render.
     */
    public void render(final RecastNavMeshComponent component, final Array<String> navMeshNames) {
        for (int i = 0; i < navMeshNames.size; ++i) {
            final NavMeshAsset navMeshAsset = component.findNavMeshAssetByName(navMeshNames.get(i));
            if (navMeshAsset != null) {
                recastDebugDraw.debugDrawNavMeshPolysWithFlags(navMeshAsset.getNavMeshData().getNavMesh(), 1);
            }
        }
    }

    /**
     * Checks if the debug renderer is enabled.
     *
     * @return True if enabled, false otherwise.
     */
    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Sets the enabled state of the debug renderer.
     *
     * @param enabled The enabled state.
     */
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
}
