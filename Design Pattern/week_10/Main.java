package week_10;

class DBConfigRepository {
  public boolean getCommentStatus() {
    return true;
  }
}


class ConfigManager {
  private DBConfigRepository dbConfigRepository;
  private static ConfigManager instance;
  private boolean commentStatus;

  private ConfigManager(DBConfigRepository dbConfigRepository) {
    this.dbConfigRepository = dbConfigRepository;
    this.commentStatus = this.dbConfigRepository.getCommentStatus();
  }

  public static synchronized ConfigManager getInstance(DBConfigRepository dbConfigRepository) {
    if (instance == null) {
      instance = new ConfigManager(dbConfigRepository);
    }
    return instance;
  }

  public boolean isCommentEnabled() {
    return commentStatus;
  }
}

