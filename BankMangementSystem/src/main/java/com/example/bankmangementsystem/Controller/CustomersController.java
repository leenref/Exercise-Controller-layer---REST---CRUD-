package com.example.bankmangementsystem.Controller;

import com.example.bankmangementsystem.ApiResponse.ApiResponse;
import com.example.bankmangementsystem.Model.Customers;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/vi/bank")
public class CustomersController {

    ArrayList<Customers> customer = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customers> getAllCustomers() {
        return customer;
    }



    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customers customers) {
        customer.add(customers);
        return new ApiResponse("Customer added successfully");
    }


    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable String id, @RequestBody Customers customers) {
        for (int i = 0; i < customer.size(); i++) {
            if (customer.get(i).getId().equals(id)) {
                customer.set(i, customers);

                return new ApiResponse("Customer updated successfully");
            }
        }
        return new ApiResponse("Customer not found");
    }


    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteTask(@PathVariable String id) {
        for (int i = 0; i < customer.size(); i++) {
            if (customer.get(i).getId().equals(id)) {
                customer.remove(i);

                return new ApiResponse("Customer deleted successfully");
            }
        }
        return new ApiResponse("Customer not found");
    }



    @PutMapping("/withdraw/{id}")
    public ApiResponse withdrawMoney(@PathVariable String id, @RequestBody double amount) {
        for (Customers c : customer) {
            if (c.getId().equals(id)) {
                if (c.getBalance() >= amount) {
                    c.setBalance(c.getBalance() - amount);
                    return new ApiResponse("Withdrawal successful New balance: " + c.getBalance());
                } else {
                    return new ApiResponse("Insufficient balance");
                }
            }
        }
        return new ApiResponse("Customer not found");
    }
}
