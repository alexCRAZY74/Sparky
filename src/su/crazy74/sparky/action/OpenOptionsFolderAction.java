package su.crazy74.sparky.action;

import java.awt.Desktop;
import su.crazy74.sparky.core.AppConfig;
import su.crazy74.sparky.core.LanguageHandler;
import java.awt.event.ActionEvent;
import java.io.IOException;
import javax.swing.AbstractAction;
import org.openide.awt.ActionID;
import org.openide.awt.ActionReference;
import org.openide.awt.ActionRegistration;
import org.openide.util.Exceptions;
import org.openide.util.NbBundle;

@ActionID(category = "Window", id = "su.crazy74.sparky.ui.OpenOptionsFolderAction")
@ActionRegistration(
        displayName = "#CTL_OpenOptionsFolderAction",
        //iconBase = "su/crazy74/sparky/icons/settings16x16.png",
        lazy = false
)
@ActionReference(path = "Menu/Window/Sparky", position = 2500)
@NbBundle.Messages("CTL_OpenOptionsFolderAction=Config")
public final class OpenOptionsFolderAction extends AbstractAction {

  public OpenOptionsFolderAction() {
    super(LanguageHandler.getDefault().getStr("menu/options_folder", "Config folder"));
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    java.io.File file = AppConfig.getConfigDir();
    if (file.isDirectory() && Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
      try {
        Desktop.getDesktop().open(file);
      } catch (IOException ex) {
        Exceptions.printStackTrace(ex);
      }
    }
  }

}
