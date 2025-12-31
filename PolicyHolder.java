package MedicalInsurance;

public class PolicyHolder {
    private int policyId;
    private int premiumAmount;
    private String policyType;
    private int years;

    private HealthInsurance healthInsurance;
    private LifeInsurance lifeInsurance;

    public PolicyHolder(String policyType ,int years){
      this.policyType=policyType;
      this.years=years;
    }
    public PolicyHolder(){

    }


    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public HealthInsurance getHealthInsurance() {
        return healthInsurance;
    }

    public void setHealthInsurance(HealthInsurance healthInsurance) {
        this.healthInsurance = healthInsurance;
    }

    public LifeInsurance getLifeInsurance() {
        return lifeInsurance;
    }

    public void setLifeInsurance(LifeInsurance lifeInsurance) {
        this.lifeInsurance = lifeInsurance;
    }

    public int getPolicyId() {
        return policyId;
    }

    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }

    public int getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(int premiumAmount) {
        this.premiumAmount = premiumAmount;
    }
}
