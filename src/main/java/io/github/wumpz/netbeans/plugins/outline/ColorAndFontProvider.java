package io.github.wumpz.netbeans.plugins.outline;

import io.github.wumpz.netbeans.plugins.outline.options.Options;
import java.awt.Color;
import java.awt.Font;
import javax.swing.text.AttributeSet;
import javax.swing.text.JTextComponent;
import javax.swing.text.StyleConstants;
import org.netbeans.api.editor.mimelookup.MimeLookup;
import org.netbeans.api.editor.settings.FontColorSettings;
import org.netbeans.modules.editor.NbEditorUtilities;

public class ColorAndFontProvider {

    /**
     * Get the colour for drawing text.
     */
    public static Color getTextColor(JTextComponent jtc) {
        String mimeType = NbEditorUtilities.getMimeType(jtc);
        FontColorSettings fcs = MimeLookup.getLookup(mimeType).lookup(FontColorSettings.class);
        AttributeSet fontColors = fcs.getFontColors("default");
        Color fg = (Color) fontColors.getAttribute(StyleConstants.Foreground);
        return fg;
    }

    public static Color getBackgroundColor(JTextComponent jtc) {
        String mimeType = NbEditorUtilities.getMimeType(jtc);
        FontColorSettings fcs = MimeLookup.getLookup(mimeType).lookup(FontColorSettings.class);
        AttributeSet fontColors = fcs.getFontColors("default");
        Color bg = (Color) fontColors.getAttribute(StyleConstants.Background);
        return bg;
    }

    public static Color getHighlightColor(JTextComponent jtc) {
        return new Color(0, 0, 0, Options.getDarkeningValue());
    }

    public static Font getFont(JTextComponent jtc) {
        String defaultFontName = "Monospaced";

        String mimeType = NbEditorUtilities.getMimeType(jtc);
        FontColorSettings fcs = MimeLookup.getLookup(mimeType).lookup(FontColorSettings.class);
        String fontName = (String) fcs.getFontColors("default").getAttribute(StyleConstants.FontFamily);
        
        Font smallFont = new Font(fontName != null ? fontName : defaultFontName, Font.PLAIN, Options.getFontSize());
        return smallFont;
    }
}
