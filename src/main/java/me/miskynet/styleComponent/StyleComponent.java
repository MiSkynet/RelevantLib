package me.miskynet.styleComponent;

import net.kyori.adventure.text.Component;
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
    public net.kyori.adventure.text.TextComponent styleComponent(String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text);
    }

    /**
     * Creates a string that contains legacy chat formation
     * @param string The string with legacy chat formation
     * @return String with legacy format applied
     * */
    public String coloredString(String string) {
        return LegacyComponentSerializer.legacySection().serialize(Component.text(string));
    }


}
