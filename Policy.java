public class Policy
{
   private int policyNumber;
   private String providerName;
   private PolicyHolder policyHolder;

   public Policy(int policyNumber, String providerName,
                 PolicyHolder policyHolder)
   {
      this.policyNumber = policyNumber;
      this.providerName = providerName;
      this.policyHolder = new PolicyHolder(policyHolder);
   }

   public int getPolicyNumber()
   {
      return policyNumber;
   }

   public String getProviderName()
   {
      return providerName;
   }

   public PolicyHolder getPolicyHolder()
   {
      return new PolicyHolder(policyHolder);
   }

   public double calculateBMI()
   {
      return (policyHolder.getWeight() * 703) /
             (policyHolder.getHeight() * policyHolder.getHeight());
   }

   public double calculatePolicyPrice()
   {
      double price = 600.0;

      if (policyHolder.getAge() > 50)
         price += 75.0;

      if (policyHolder.getSmokingStatus().equalsIgnoreCase("smoker"))
         price += 100.0;

      if (calculateBMI() > 35)
         price += (calculateBMI() - 35) * 20;

      return price;
   }

   public String toString()
   {
      return String.format(
         "Policy Number: %d\n" +
         "Provider Name: %s\n" +
         "%s\n" +
         "Policyholder's BMI: %.2f\n" +
         "Policy Price: $%.2f\n",
         policyNumber,
         providerName,
         policyHolder.toString(),
         calculateBMI(),
         calculatePolicyPrice());
   }
}