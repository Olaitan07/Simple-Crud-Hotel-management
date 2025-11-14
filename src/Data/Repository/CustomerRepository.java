package Data.Repository;

import Data.Model.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {
    private List <Customer> customers = new ArrayList<>();
    // add customer
    public void add(Customer customer){
        customers.add(customer);
    }
    // List all customer
    public List<Customer> getAllCustomers(){
        return customers;
    }
    // get customer by id
    public Customer getCustomerById(int customerId){
        for (int i=0; i<customers.size(); i++){
            if (customers.get(i).getCustomerId() == customerId){
                return  customers.get(i);
            }
        }
        return null;
    }
    // find customer by email
    public Customer getCustomerByEmail(String email ){
    for (int i=0; i<customers.size(); i++){
        if(customers.get(i).getEmail().equals(email) ){
            return customers.get(i);
        }
    }
    return  null;
    }
    // delete customer by id
    public void delete(int id ){
        for (int i=0; i<customers.size(); i++){
            if(customers.get(i).getCustomerId() == id){
                customers.remove(i);
                break;
            }
        }
    }
}
