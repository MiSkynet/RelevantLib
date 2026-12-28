package me.miskynet.styleComponent;

import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.awt.*;

/**
 * The style component is a {@link TextComponent} that can by default use
 * legacy chat formats
 * */
public class StyleComponent {

    /**
     * Create a new styleComponent
     * @param text The text with legacy chat format
     * @return {@link TextComponent}
     * */
    public net.kyori.adventure.text.TextComponent text(String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text);
    }
}
