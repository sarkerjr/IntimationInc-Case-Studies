interface Rule {
  boolean apply(PatientProfile patient);
}


class PatientProfile {
}


interface Specialization {
  void addRule(Rule rule);

  void runDiagnostics(PatientProfile patient);
}


interface ComplianceRule {
  void checkCompliance(PatientProfile patient);
}



class DiagnosticEngine {
  private Specialization specialization;
  private ComplianceRule complianceRule;

  public DiagnosticEngine(Specialization specialization, ComplianceRule complianceRule) {
    this.specialization = specialization;
    this.complianceRule = complianceRule;
  }

  public void diagnose(PatientProfile patient) {
    specialization.runDiagnostics(patient);
    complianceRule.checkCompliance(patient);
  }
}
