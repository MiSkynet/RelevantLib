package me.miskynet.styleComponent;

import net.kyori.adventure.text.format.TextDecoration;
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

    /**
     * Create a new styleComponent with defined italic boolean value
     * @param italic Whether the text should be italic or not
     * @param text The text with legacy chat format
     * @return {@link TextComponent}
     * */
    public net.kyori.adventure.text.TextComponent text(boolean italic, String text) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(text).decoration(TextDecoration.ITALIC, italic);
    }
}
