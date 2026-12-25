package su.crazy74.sparky.core;

import java.io.File;
import java.io.IOException;
import org.openide.filesystems.FileUtil;
import org.openide.util.Exceptions;

public class FileStorage extends Storage {

  protected File assignedFile = null;

  public FileStorage(File file) {
    this.assignedFile = file;
  }

  public FileStorage Load() {
    if (this.assignedFile == null) {
      return this;
    }

    File file = this.assignedFile;
    try {
      String content = new String(java.nio.file.Files.readAllBytes(file.toPath()), "UTF-8");
      String ext = FileUtil.toFileObject(this.assignedFile).getExt().toLowerCase();

      Storage tmp = "md".equals(ext) ? Storage.fromMarkdown(content) : Storage.fromJson(content);
      this.data = tmp.getRaw();

    } catch (IOException e) {
    }
    return this;
  }

  public FileStorage Save() {
    if (this.assignedFile == null || this.data == null) {
      return this;
    }
    try {
      if (!this.assignedFile.exists()) {
        this.assignedFile.createNewFile();
      }
      String finalContent;
      String ext = FileUtil.toFileObject(this.assignedFile).getExt().toLowerCase();

      if ("md".equals(ext)) {
        finalContent = this.toMarkdown();
      } else {
        finalContent = this.toFmtJson();
      }

      java.nio.file.Files.write(this.assignedFile.toPath(), finalContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    } catch (IOException e) {
      Exceptions.printStackTrace(e);
    }
    return this;
  }

}
