package me.jestem.talk_chat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.awt.*;

public class ConfigScreen extends Screen {
    protected ConfigScreen(Component component) {
        super(component);
    }

    private int textWidth(String string) {
        return this.font.width(Component.translatable(string));
    }

    @Override
    protected void init() {
        StringWidget titleWidget = new StringWidget(this.width/2-textWidth("title.talk_chat.config")/2, 10, textWidth("title.talk_chat.config"), 10, Component.translatable("title.talk_chat.config"), this.font);

        // ENABLED
        Component enabledLabel = Config.config.enabled ? Component.translatable("manageServer.resourcePack.enabled") : Component.translatable("manageServer.resourcePack.disabled");
        Button enabledWidget = Button.builder(enabledLabel, (btn) -> {
            if(Config.config.enabled) {
                btn.setMessage(Component.translatable("manageServer.resourcePack.disabled"));
                Config.config.enabled = false;
            } else {
                btn.setMessage(Component.translatable("manageServer.resourcePack.enabled"));
                Config.config.enabled = true;
            }
        }).bounds(this.width/2-60, 30, 120, 20).build();


        // TYPING
        StringWidget sndLabelWidget = new StringWidget(this.width/2-170, 90, 150, 10, Component.translatable("text.talk_chat.type_sound"), this.font);
        EditBox sndInputWidget = new EditBox(this.font, this.width/2-170, 100, 150, 20, Component.translatable("input.talk_chat.type_sound"));
        sndInputWidget.setMaxLength(2137);
        sndInputWidget.setValue(Config.config.type.sound);

        // TYPING DELAY
        StringWidget delayLabelWidget = new StringWidget(this.width/2-170, 130, 150, 10, Component.translatable("text.talk_chat.type_delay"), this.font);
        EditBox delayInputWidget = new EditBox(this.font, this.width/2-170, 140, 150, 20, Component.translatable("input.talk_chat.type_delay"));
        delayInputWidget.setMaxLength(6);
        delayInputWidget.setValue(String.valueOf(Config.config.type.delay));


        // DELETING
        StringWidget delLabelWidget = new StringWidget(this.width/2+20, 90, 150, 10, Component.translatable("text.talk_chat.delete_sound"), this.font);
        EditBox delInputWidget = new EditBox(this.font, this.width/2+20, 100, 150, 20, Component.translatable("input.talk_chat.delete_sound"));
        delInputWidget.setMaxLength(2137);
        delInputWidget.setValue(Config.config.delete.sound);

        // DELETING DELAY
        StringWidget delDelayLabelWidget = new StringWidget(this.width/2+20, 130, 150, 10, Component.translatable("text.talk_chat.delete_delay"), this.font);
        EditBox delDelayInputWidget = new EditBox(this.font, this.width/2+20, 140, 150, 20, Component.translatable("input.talk_chat.delete_delay"));
        delayInputWidget.setMaxLength(6);
        delDelayInputWidget.setValue(String.valueOf(Config.config.delete.delay));


        Button saveButtonWidget = Button.builder(Component.translatable("structure_block.button.save"), (btn) -> {
            if(!sndInputWidget.getValue().isBlank()) {
                Config.config.type.sound = sndInputWidget.getValue();
                Config.config.delete.sound = delInputWidget.getValue();
                if(Integer.parseInt(delayInputWidget.getValue()) < 0) {
                    Config.config.type.delay = 0;
                } else {
                    Config.config.type.delay = Integer.parseInt(delayInputWidget.getValue());
                }

                if(Integer.parseInt(delDelayInputWidget.getValue()) < 0) {
                    Config.config.delete.delay = 0;
                } else {
                    Config.config.delete.delay = Integer.parseInt(delDelayInputWidget.getValue());
                }
            }
            try {
                Config.save();
                this.onClose();
            } catch (Exception e) {
                System.err.println("[TalkChat] Error occured when saving config!");
                e.printStackTrace();
            }
        }).bounds(this.width/2-60, this.height-30, 120, 20).build();

        this.addRenderableWidget(titleWidget);
        this.addRenderableWidget(enabledWidget);


        this.addRenderableWidget(sndLabelWidget);
        this.addRenderableWidget(sndInputWidget);

        this.addRenderableWidget(delayLabelWidget);
        this.addRenderableWidget(delayInputWidget);

        this.addRenderableWidget(delLabelWidget);
        this.addRenderableWidget(delInputWidget);

        this.addRenderableWidget(delDelayLabelWidget);
        this.addRenderableWidget(delDelayInputWidget);

        this.addRenderableWidget(saveButtonWidget);
    }
}
