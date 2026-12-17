package com.example.exercise02crud.CustomerController;

import com.example.exercise02crud.Api.ApiResponse;
import com.example.exercise02crud.Model.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v2/customers")
public class CustomerController {

    //Create new ArrayList.
    ArrayList<Customers> customer = new ArrayList<>();

    //point 1: Get all the customers.
    @GetMapping("/get-customers")
    public ArrayList<Customers> getCustomers() {
        return customer;
    }

    //point 2: Add new Customer.
    @PostMapping("/add-customers")
    public ApiResponse addCustomers(@RequestBody Customers customers) {
        customer.add(customers);
        return new ApiResponse("Add Customer successfully");
    }

    //point 3: Update Customers.
    @PutMapping("/update-customers/{index}")
    public ApiResponse updateCustomers(@PathVariable int index, @RequestBody Customers customers) {
        if (index >= 0 && index < customer.size()) {
            customer.set(index, customers);
            return new ApiResponse("Update Customer successfully");
        } else {
            return new ApiResponse("Customer not found");
        }
    }

    //point 4: Delete Customers.
    @DeleteMapping("/deleted-customers/{index}")
    public ApiResponse deleteCustomers(@PathVariable int index) {
        if (index >= 0 && index < customer.size()) {
            customer.remove(index);
            return new ApiResponse("Delete Customer successfully");
        } else {
            return new ApiResponse("Customer not found");
        }
    }

    //point 5: Deposit money to customer.
    @PutMapping("/deposit/{index}/{amount}")
    public ApiResponse deposit(@PathVariable int index, @PathVariable double amount) {
        if (index < 0 || index >= customer.size()) {
            return new ApiResponse("Customer not found");
        } else if (amount <= 0) {
            return new ApiResponse("Invalid amount");
        } else {
            Customers c = customer.get(index);
            c.setBalance(c.getBalance() + amount);
            return new ApiResponse("Deposit successfully");
        }
    }

    //point 6: Withdraw money from customer.
    @PutMapping("/withdraw/{index}/{amount}")
    public ApiResponse withdraw(@PathVariable int index, @PathVariable double amount) {
        if (index < 0 || index >= customer.size()) {
            return new ApiResponse("Customer not found");
        } else if (amount <= 0) {
            return new ApiResponse("Invalid amount");
        } else if (amount > customer.get(index).getBalance()) {
            return new ApiResponse("Balance is not enough");
        } else {
            Customers c = customer.get(index);
            c.setBalance(c.getBalance() - amount);
            return new ApiResponse("Withdraw successfully");
        }
    }
}
