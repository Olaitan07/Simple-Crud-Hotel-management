package Service;

import DTO.Request.CustomerRequestDTO;
import DTO.Request.UpdateCustomerRequestDTO;
import DTO.Response.CustomerResponseDTO;
import Data.Model.Customer;
import Data.Repository.CustomerRepository;

import java.util.List;

public class CustomerService {
    public CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;

    }

    //Register new room
    public CustomerResponseDTO addNewCustomer(CustomerRequestDTO customerRequestDTO) {

        Customer existingCustomer = customerRepository.getCustomerByEmail(customerRequestDTO.getEmail());
        if (existingCustomer != null) {
            CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();
            customerResponseDTO.setMessage("The customer " + customerRequestDTO.getName() + " already exists");
            return customerResponseDTO;
        }

        Customer newCustomer = new Customer();
        int id = customerRepository.getAllCustomers().size() + 1;
        newCustomer.setCustomerId(id);
        newCustomer.setName(customerRequestDTO.getName());
        newCustomer.setEmail(customerRequestDTO.getEmail());
        newCustomer.setPhoneNumber(customerRequestDTO.getPhoneNumber());
        customerRepository.add(newCustomer);


        CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();
        customerResponseDTO.setMessage("Customer created successfully");
        return customerResponseDTO;
    }


    // get customer by id
    public Customer getCustomerById(int id) {
        return customerRepository.getCustomerById(id);

    }

    // get customer by email
    public Customer getCustomerByEmail(String email) {
        Customer foundCustomer = customerRepository.getCustomerByEmail(email);
        if (foundCustomer != null) {
            return foundCustomer;
        }
        return null;
    }

   //  delete customer
    public void deleteCustomer(int id){
        customerRepository.delete(id);
    }
    //get AllCustomer
    public List<Customer> getAllCustomers(){
        return customerRepository.getAllCustomers();
    }
}









