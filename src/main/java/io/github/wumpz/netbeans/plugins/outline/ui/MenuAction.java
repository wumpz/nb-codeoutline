package io.github.wumpz.netbeans.plugins.outline.ui;

import io.github.wumpz.netbeans.plugins.outline.options.Options;
import java.awt.event.ActionEvent;
import org.netbeans.api.editor.EditorActionRegistration;
import org.openide.util.NbBundle;

@EditorActionRegistration(name = "toggle-outline-view",
        menuPath = "View",
        menuPosition = 1000,
        preferencesKey = Options.KEY_OUTLINE,
        preferencesDefault = Options.DEFAULT_OUTLINE
)
@NbBundle.Messages("toggle-outline-view=Show O&utline")
public class MenuAction extends javax.swing.AbstractAction {

    @Override
    public void actionPerformed(ActionEvent e) {
    }

}
