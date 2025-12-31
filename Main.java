package MedicalInsurance;

/* Algorithm
Level 1
create 3 entities
1.PolicyHolder 4 variable(know-policyType,years)(unknown-policyId,premiumAmount)(get/set)
create constructor
2.LifeInsurance 2 variable(know-policyId,premiumAmount)(get/set)
             3 methods(activatePolicy,terminatePolicy,familycoverage)
3.HealthInsurance 2 variable(know-policyId,premiumAmount)(get/set)
             3 methods(activatePolicy,terminatePolicy,freeHealthChekupAdded)
 Main( create 3 objects and assign a value use setter method
 */

public class Main {
    public static void main(String[] args){
        PolicyHolder policyHolder1=new PolicyHolder("HealthInsurance",3);

        PolicyHolder policyHolder2=new PolicyHolder();
        policyHolder2.setPolicyType("Life Insurance");
        policyHolder2.setYears(5);
        System.out.println("====Health Insurance====");
        if(policyHolder1.getPolicyType()=="Health Insurance");
        HealthInsurance healthInsurance=new HealthInsurance(123,4000,policyHolder1);
        healthInsurance.setPolicyHolder(policyHolder1);
        healthInsurance.activatePolicy();
        healthInsurance.freeHealthCheckup();
        policyHolder1.setHealthInsurance(healthInsurance);

        System.out.println("====Life Insurance====");
        if(policyHolder2.getPolicyType()=="Life Insurance");
        LifeInsurance lifeInsurance=new LifeInsurance(124,7000,policyHolder2);
        lifeInsurance.activatePolicy(124);
        lifeInsurance.familyCoverage();
        lifeInsurance.setPolicyHolder(policyHolder2);
        policyHolder2.setLifeInsurance(lifeInsurance);




    }
}
