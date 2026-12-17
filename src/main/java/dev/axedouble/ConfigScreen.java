package dev.axedouble;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen {
    private final Screen parent;

    public ConfigScreen(Screen parent) {
        super(Component.literal("Axe Double Click"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        addRenderableWidget(Button.builder(label(), button -> {
            Config.enabled = !Config.enabled;
            Config.save();
            button.setMessage(label());
        }).bounds(width / 2 - 100, height / 2 - 24, 200, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .bounds(width / 2 - 100, height / 2 + 4, 200, 20).build());
    }

    private static Component label() {
        return Component.literal("Double click: " + (Config.enabled ? "ON" : "OFF"));
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
