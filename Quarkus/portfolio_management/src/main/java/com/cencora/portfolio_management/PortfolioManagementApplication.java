package com.cencora.portfolio_management;

import com.cencora.portfolio_management.model.Investment;
import com.cencora.portfolio_management.model.Type;
import com.cencora.portfolio_management.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class PortfolioManagementApplication implements CommandLineRunner {

    @Autowired
    private InvestmentService investmentService;

    public static void main(String[] args) {
        SpringApplication.run(PortfolioManagementApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("=== Investment CRUD Menu ===");
            System.out.println("1. Create Investment");
            System.out.println("2. Read All Investments");
            System.out.println("3. Read Investment By ID");
            System.out.println("4. Delete Investment By ID");
            System.out.println("5. Delete Investment (object)");
            System.out.println("6. Delete Multiple Investments");
            System.out.println("7. Order BY Date");
            System.out.println("8. Update All BY Id");
            System.out.println("9. Top investment per type (max profit)");
            System.out.println("10. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: // CREATE
                    Investment inv = new Investment(
                            "INV002",
                            Type.FD,
                            "samsun stock",
                            LocalDate.of(2025,12,2),
                            1500.0,
                            1590.0
                    );
                    investmentService.saveInvestment(inv);
                    break;

                case 2: // READ ALL
                    investmentService.findAllInvestments().forEach(System.out::println);
                    break;

                case 3: // READ BY ID
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine();
                    investmentService.findInvestmentById(id);
                    break;

                case 4: // DELETE BY ID
                    System.out.print("Enter ID to delete: ");
                    String delId = scanner.nextLine();
                    investmentService.deleteInvestmentById(delId);
                    break;

                case 5: // DELETE OBJECT
                    Investment dummy = new Investment(
                            "INV002",
                            Type.BOND,
                            "Govt bond",
                            LocalDate.now(),
                            1000.0,
                            1020.0
                    );
                    investmentService.deleteInvestment(dummy);
                    break;

                case 6: // DELETE MULTIPLE
                    Investment inv1 = new Investment("INV003", Type.FUND, "Mutual fund", LocalDate.now(), 500.0, 520.0);
                    Investment inv2 = new Investment("INV004", Type.CRYPTO, "Bitcoin", LocalDate.now(), 30000.0, 31000.0);
                    List<Investment> list = new ArrayList<>();
                    list.add(inv1);
                    list.add(inv2);
                    investmentService.deleteInvestments(list);
                    break;

                case 7: // EXIT
                    investmentService.orderByDate();
                    break;

                case 8: // EXIT
                    investmentService.updateById(
                            "INV001",
                            Type.SHARE,
                            "Updated Apple stock",
                            LocalDate.now(),
                            160.0,
                            170.0
                    );
                    break;
                case 9: // EXIT
                    investmentService.getTopInvestmentsByType().forEach(System.out::println);
                    break;
                case 10: // EXIT
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
