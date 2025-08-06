package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.services.Services;

import java.util.ArrayList;
import java.util.List;

import static com.hdfc.bank.models.Loan.COMPANY_NAME;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Services service = new Services();

        List<Loan> loans= new ArrayList<>();
        Loan ln2 = new PersonalLoan("Arya",7878,2,"Car");
        Loan ln = new HomeLoan("Soham",7878,1,"Bandra");

        loans.add(ln2);
        loans.add(ln);

        System.out.println(COMPANY_NAME);

        for(Loan l1 : loans )
        {
             l1.printDetails();
            service.printEMDetails(ln);
            service.printPurpose(ln);
        }


        System.out.println();
        System.out.println("Calling toString method implicitly and explicitly");
        System.out.println(ln.toString());
        System.out.println(ln);
    }
}