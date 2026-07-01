import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class PolicyDemo
{
   public static void main(String[] args) throws IOException
   {
      ArrayList<Policy> policies = new ArrayList<>();

      File file = new File("PolicyInformation.txt");
      Scanner inputFile = new Scanner(file);

      int smokerCount = 0;
      int nonSmokerCount = 0;

      while (inputFile.hasNext())
      {
         int policyNumber = inputFile.nextInt();
         inputFile.nextLine();

         String providerName = inputFile.nextLine();
         String firstName = inputFile.nextLine();
         String lastName = inputFile.nextLine();

         int age = inputFile.nextInt();
         inputFile.nextLine();

         String smokingStatus = inputFile.nextLine();

         double height = inputFile.nextDouble();
         double weight = inputFile.nextDouble();

         if (inputFile.hasNextLine())
            inputFile.nextLine();

         PolicyHolder holder =
            new PolicyHolder(firstName, lastName, age,
                             smokingStatus, height, weight);

         Policy policy =
            new Policy(policyNumber, providerName, holder);

         policies.add(policy);

         if (smokingStatus.equalsIgnoreCase("smoker"))
            smokerCount++;
         else
            nonSmokerCount++;
      }

      inputFile.close();

      for (Policy policy : policies)
      {
         System.out.println(policy);
      }

      System.out.println("The number of policies with a smoker is: "
                         + smokerCount);

      System.out.println("The number of policies with a non-smoker is: "
                         + nonSmokerCount);
   }
}