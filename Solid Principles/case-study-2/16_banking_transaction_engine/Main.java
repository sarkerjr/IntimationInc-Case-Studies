interface Validator {
  void validate();
}


interface Poster {
  void post();
}


interface RollbackHandler {
  void rollback();
}


interface Logger {
  void log(String message);
}


class Transaction {
  private final Validator validator;
  private final Poster poster;
  private final RollbackHandler rollbackHandler;
  private final Logger logger;

  public Transaction(Validator validator, Poster poster, RollbackHandler rollbackHandler,
      Logger logger) {
    this.validator = validator;
    this.poster = poster;
    this.rollbackHandler = rollbackHandler;
    this.logger = logger;
  }

  public void execute() {
    validator.validate();
    poster.post();
    logger.log("Transaction executed successfully");
  }

  public void rollback() {
    rollbackHandler.rollback();
    logger.log("Transaction rolled back");
  }
}

