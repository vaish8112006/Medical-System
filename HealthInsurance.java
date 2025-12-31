package MedicalInsurance;

public class HealthInsurance {
    private int policyId;
    private int premiumAmount;

    private PolicyHolder policyHolder;
    public HealthInsurance(int policyId,int premiumAmount,PolicyHolder policyHolder){
        this.policyId=policyId;
        this.premiumAmount=premiumAmount;
        this.policyHolder=policyHolder;
    }

    public int getPolicyId() {
        return policyId;
    }

    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }

    public int getPremiumAmount(){
        return premiumAmount;
    }

    public void setPremiumAmount(int premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public void activatePolicy(){
        this.premiumAmount=policyHolder.getYears()*this.premiumAmount;
        System.out.println("Policy Activated");
        System.out.println("Premium Amount:" + premiumAmount);
    }
    public void terminatePolicy(){
        System.out.println("Policy terminated");
    }
    public void freeHealthCheckup(){
        System.out.println("Free Health Checkup Added");
    }

    public PolicyHolder getPolicyHolder() {
        return policyHolder;
    }

    public void setPolicyHolder(PolicyHolder policyHolder) {
        this.policyHolder = policyHolder;
    }
}
