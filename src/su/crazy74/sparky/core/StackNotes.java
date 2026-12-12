package su.crazy74.sparky.core;

import java.io.File;
import java.io.IOException;
import org.openide.filesystems.FileObject;
import org.openide.filesystems.FileUtil;
import org.openide.util.Exceptions;
import su.crazy74.sparky.interfaces.i_GermanProject;

public class StackNotes {

  protected Storage Data = null;
  protected File assignedFile = null;
  protected ProjectHandler hProject = null;
  
  public StackNotes Add(Object value){
    if (this.hProject == null) {
      return this;
    }
    if (this.Data == null) {
      this.Data = new Storage();
    }
    this.Data.set(this.timeKey(), value);
    this.CheckSize();
    this.Save();
    return this;
  }
  
  protected void CheckSize(){
    int maxBytes = AppConfig.getInt("StackNotes/maxSizeBytes");
    if (maxBytes <= 0) {
      maxBytes = 100000;
    }
    java.util.List<String> keys = this.storage().childrenKeys();
    if (keys == null || keys.isEmpty()) {
      return;
    }
    java.util.Collections.sort(keys);
    while (keys.size() > 1 && getContentSize() > maxBytes) {
      String oldestKey = keys.remove(0);
      this.Data.Remove(oldestKey);
    }
  }
  
  protected int getContentSize(){
    if (this.Data == null) {
      return 0;
    }
    String content;
    if (this.assignedFile != null && this.assignedFile.getName().toLowerCase().endsWith(".md")) {
      content = this.Data.toMarkdown();
    } else {
      content = this.Data.toFmtJson();
    }
    return content.getBytes(java.nio.charset.StandardCharsets.UTF_8).length;
  }

  public static StackNotes Open(i_GermanProject project) {
    return Open(project.getHandler().getNotesFile());
  }

  public static StackNotes Open(ProjectHandler handler) {
    StackNotes instance = Open(handler.getNotesFile());
    instance.hProject = handler;
    return instance;
  }

  public static StackNotes Open(FileObject file) {
    return Open(FileUtil.toFile(file));
  }

  public static StackNotes Open(File file) {
    StackNotes instance = new StackNotes();
    instance.assignedFile = file;
    instance.Load();
    return instance;
  }

  protected String timeKey() {
    return java.time.Instant.now().toString();
  }

  public Storage storage() {
    if (this.Data == null) {
      this.Data = new Storage();
    }
    return this.Data;
  }

  public StackNotes Load() {
    if (this.assignedFile == null) {
      this.Data = new Storage();
      return this;
    }

    File file = this.assignedFile;
    try {
      String content = new String(java.nio.file.Files.readAllBytes(file.toPath()), "UTF-8");

      String ext = FileUtil.toFileObject(this.assignedFile).getExt().toLowerCase();

      if ("md".equals(ext)) {
        this.Data = Storage.fromMarkdown(content);
      } else {
        this.Data = Storage.fromJson(content);
      }

    } catch (IOException e) {
      this.Data = new Storage();
    }
    return this;
  }

  public StackNotes Save() {
    if (this.assignedFile == null || this.Data == null) {
      return this;
    }

    try {
      if (!this.assignedFile.exists()) {
        this.assignedFile.createNewFile();
      }
      String finalContent;
      String ext = FileUtil.toFileObject(this.assignedFile).getExt().toLowerCase();

      if ("md".equals(ext)) {
        // Собираем карту обратно в Markdown структуру
        finalContent = this.Data.toMarkdown();
      } else {
        // Иначе генерим форматированный JSON
        finalContent = this.Data.toFmtJson();
      }

      java.nio.file.Files.write(this.assignedFile.toPath(), finalContent.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    } catch (IOException e) {
      Exceptions.printStackTrace(e);
    }
    return this;
  }

}
