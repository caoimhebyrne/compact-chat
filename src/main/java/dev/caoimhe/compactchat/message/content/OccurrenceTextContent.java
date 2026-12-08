package dev.caoimhe.compactchat.message.content;

import dev.caoimhe.compactchat.config.Configuration;
import net.minecraft.text.MutableText;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

import java.util.Optional;

public class OccurrenceTextContent implements PlainTextContent {
    private final int occurrences;

    public OccurrenceTextContent(final int occurrences) {
        this.occurrences = occurrences;
    }

    public static MutableText create(final int occurrences) {
        return MutableText.of(new OccurrenceTextContent(occurrences));
    }

    @Override
    public String string() {
        if (this.occurrences >= Configuration.instance().maximumOccurrences) {
            return " (" + Configuration.instance().maximumOccurrences + "+)";
        }

        return " (" + this.occurrences + ")";
    }

    @Override
    //#if MC >= 26.4
    //$$ public <T> Optional<T> visitUnbounded(FormattedText.StyledContentConsumer<T> visitor, Style style) {
    //#else
    public <T> Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) {
    //#endif
        return visitor.accept(style, this.string());
    }

    @Override
    //#if MC >= 26.4
    //$$ public <T> Optional<T> visitUnbounded(FormattedText.ContentConsumer<T> visitor) {
    //#else
    public <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
    //#endif
        return visitor.accept(this.string());
    }

    @Override
    public String toString() {
        return "compactChatTextOccurrences{occurrences = " + this.occurrences + "}";
    }
}
