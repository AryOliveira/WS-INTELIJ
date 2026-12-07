package app;
import services.TaxService;

import java.util.*;

   public class Program {

       Locale.setDefaut(Locale.US);
       Scanner sc = new Scanner(Systen.in);

       TaxService taxService = new TaxService();

       System.out.println(taxService.tax(amout 4000.0));

       /*

       Locale.setDefault(Locale.US);
       Scanner sc = new Scanner(System.in);
       System.out.print("Nome: ");
       String name = sc.nextLine();
       System.out.print("Salario bruto: ");
       double grossSalary = sc.nextDouble();
       double netSalary = grossSalary * 0.7;
       System.out.printf("Salario liquido = %.2f%n", netSalary);


       */
       sc.close();



    }



