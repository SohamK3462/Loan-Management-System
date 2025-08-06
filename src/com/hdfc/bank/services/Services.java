package com.hdfc.bank.services;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loan;
import com.hdfc.bank.models.PersonalLoan;

public class Services {

    public void printEMDetails(Loan loan)
    {
        double ln  = loan.calculateEMI();
        System.out.println("| EMI: "+ln);
    }

    public void printPurpose(Loan loan)
    {
        if(loan instanceof HomeLoan)
        {
            System.out.println("Property Address: "+((HomeLoan) loan).getPropertyAddress());
            System.out.println();
        }
        else if(loan instanceof PersonalLoan){
            System.out.println("Purpose: "+((PersonalLoan) loan).getPurpose());
            System.out.println();
        }
    }




}
