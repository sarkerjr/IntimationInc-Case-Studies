import java.util.ArrayList;

interface Integration {
  String communicate(String message);
}


interface Command {
  String process();
}


class VoiceCommand implements Command {
  public String process() {
    return "VoiceCommand processed";
  }
}


class ChatCommand implements Command {
  public String process() {
    return "ChatCommand processed";
  }
}


interface Assistant {
  void chat(Command command);

  void addIntegration(Integration integration);
}


class AIAssistant implements Assistant {
  ArrayList<Integration> integrations;

  AIAssistant() {
    this.integrations = new ArrayList<Integration>();
  }

  public void addIntegration(Integration integration) {
    this.integrations.add(integration);
  }

  public void chat(Command command) {}
}
