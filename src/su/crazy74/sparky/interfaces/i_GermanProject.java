package su.crazy74.sparky.interfaces;

import org.netbeans.api.project.Project;
import su.crazy74.sparky.core.Storage;
import org.openide.filesystems.FileObject;
import su.crazy74.sparky.core.ProjectHandler;

public interface i_GermanProject {
	public String getDisplayName();
	public String getCompanyKey();
	public Storage getInformation();
	public Storage config();
	public Project getHandle();
  public ProjectHandler getHandler();
	public FileObject getFolder();
	public FileObject getPluginDir();
}
