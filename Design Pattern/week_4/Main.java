package week_4;

class HadithApi {
  public String getHadith() {
    if (Math.random() < 0.5) {
      return "";
    }
    return "Hadith of the day.";
  }
}


class HadithProxy {
  private HadithApi hadithApi;
  private int maxRetries;

  public HadithProxy(HadithApi hadithApi, int maxRetries) {
    this.hadithApi = hadithApi;
    this.maxRetries = maxRetries;
  }

  public String getHadith() {
    String result = "";
    int attempts = 0;

    while (attempts < maxRetries) {
      result = hadithApi.getHadith();
      if (!result.isEmpty()) {
        return result;
      }
      attempts++;
    }

    return "Please try again later.";
  }
}

