package io.github.defalt.autotorch.client.integration;

import io.github.defalt.autotorch.application.ManageSettings;
import io.github.defalt.autotorch.domain.AutoTorchSettings;
import net.ethrocky.pane.core.Component;
import net.ethrocky.pane.core.State;
import net.ethrocky.pane.core.layout.Flex;
import net.ethrocky.pane.core.style.Style;
import net.ethrocky.pane.core.style.Theme;
import net.ethrocky.pane.render.PaneRenderer;
import net.ethrocky.pane.runtime.PaneOverlay;
import net.ethrocky.pane.runtime.PaneScreen;
import net.ethrocky.pane.widget.Button;
import net.ethrocky.pane.widget.Checkbox;
import net.ethrocky.pane.widget.Label;
import net.ethrocky.pane.widget.NumberField;
import net.ethrocky.pane.widget.Panel;
import net.ethrocky.pane.widget.ScrollContainer;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

import static com.mojang.blaze3d.platform.InputConstants.KEY_ESCAPE;
import static io.github.defalt.autotorch.domain.AutoTorchSettings.*;

final class AutoTorchConfigScreen extends PaneScreen {
    private static final Logger LOGGER = LoggerFactory.getLogger("autotorch");
    private static final int LAVENDER = 0xFFB4BEFE;
    private static final int MAX_WIDTH = 344;
    private static final int MAX_FORM_HEIGHT = 164;

    private final Screen parent;
    private final ManageSettings settings;
    private final State<Boolean> enabled;
    private final State<Boolean> accuratePlacement;
    private final State<Integer> lightLevel;
    private final State<Boolean> hudVisible;
    private final State<Integer> hudX;
    private final State<Integer> hudY;
    private final State<String> feedback = State.of("");
    private final ScrollContainer form = ScrollContainer.of(MAX_FORM_HEIGHT);

    AutoTorchConfigScreen(Screen parent, ManageSettings settings) {
        super(text("text.autoconfig.autotorch.title"), new SettingsPanel());
        this.parent = parent;
        this.settings = settings;
        AutoTorchSettings current = settings.current();
        enabled = State.of(current.enabled());
        accuratePlacement = State.of(current.accuratePlacement());
        lightLevel = State.of(current.lightLevel());
        hudVisible = State.of(current.hudVisible());
        hudX = State.of(current.hudX());
        hudY = State.of(current.hudY());

        Component placement = section("autotorch.config.placement");
        placement.add(Checkbox.of(option("enabled"), enabled));
        placement.add(numberRow("lightLevel", lightLevel, MIN_LIGHT_LEVEL, MAX_LIGHT_LEVEL));
        placement.add(Checkbox.of(option("accuratePlacement"), accuratePlacement)
                .tooltip(text("autotorch.config.accurate_tooltip")));

        Component hud = section("autotorch.config.hud");
        hud.add(Checkbox.of(option("hudVisible"), hudVisible));
        hud.add(numberRow("hudX", hudX, MIN_HUD_POSITION, MAX_HUD_POSITION));
        hud.add(numberRow("hudY", hudY, MIN_HUD_POSITION, MAX_HUD_POSITION));

        form.align(Flex.Align.STRETCH);
        form.add(Panel.column().align(Flex.Align.STRETCH).style(Style.empty().padding(0).gap(8))
                .add(placement).add(hud));

        Component actions = Panel.row().align(Flex.Align.CENTER)
                .justify(Flex.Justify.SPACE_BETWEEN).style(Style.empty().padding(0).gap(4));
        actions.add(Button.of(text("autotorch.config.restore")).onClick(this::restoreDefaults));
        actions.add(Panel.row().style(Style.empty().padding(0).gap(4))
                .add(Button.of(text("gui.cancel")).onClick(this::onClose))
                .add(Button.of(text("autotorch.config.save")).onClick(this::saveDraft)));

        root().align(Flex.Align.STRETCH)
                .add(Label.of(getTitle().getString()))
                .add(form)
                .add(actions)
                .add(Label.of(feedback).dim(true));
    }

    @Override
    protected void init() {
        var theme = PaneOverlay.theme();
        root().style(Style.empty().width(Math.min(MAX_WIDTH, Math.max(1, width - 16)))
                .padding(10).gap(6).bg(theme.surface()).borderColor(theme.border()).borderWidth(1));
        form.style(Style.empty().padding(0).height(Math.min(MAX_FORM_HEIGHT, Math.max(1, height - 82))));
        super.init();
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == KEY_ESCAPE) {
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(parent);
    }

    private void restoreDefaults() {
        enabled.set(DEFAULTS.enabled());
        accuratePlacement.set(DEFAULTS.accuratePlacement());
        lightLevel.set(DEFAULTS.lightLevel());
        hudVisible.set(DEFAULTS.hudVisible());
        hudX.set(DEFAULTS.hudX());
        hudY.set(DEFAULTS.hudY());
        feedback.set("");
    }

    private void saveDraft() {
        try {
            settings.save(new AutoTorchSettings(enabled.get(), accuratePlacement.get(), lightLevel.get(),
                    hudVisible.get(), hudX.get(), hudY.get()));
            onClose();
        } catch (IOException exception) {
            LOGGER.warn("Could not save AutoTorch settings", exception);
            feedback.set(text("autotorch.config.save_failed"));
        }
    }

    private static Component section(String key) {
        return Panel.column().align(Flex.Align.STRETCH).style(Style.empty().gap(4).padding(0))
                .add(Label.of(text(key)).dim(true));
    }

    private static Component numberRow(String key, State<Integer> value, int min, int max) {
        var field = NumberField.integer(value, min, max).nudgeOnScroll(false);
        field.style(Style.empty().width(48));
        return Panel.row().align(Flex.Align.CENTER).justify(Flex.Justify.SPACE_BETWEEN)
                .style(Style.empty().padding(0).gap(4))
                .add(Label.of(option(key)).target(field)).add(field);
    }

    private static String option(String key) {
        return text("text.autoconfig.autotorch.option." + key);
    }

    private static String text(String key) {
        return net.minecraft.network.chat.Component.translatable(key).getString();
    }

    private static final class SettingsPanel extends Component {
        private SettingsPanel() {
            direction(Flex.Direction.COLUMN);
        }

        @Override
        public void paint(PaneRenderer renderer, Theme theme) {
            super.paint(renderer, new Theme(
                    theme.surface(), theme.surfaceRaised(), theme.text(), theme.textDim(),
                    LAVENDER, theme.border(), theme.padding(), theme.gap()
            ));
        }
    }
}
