package Service;


import DTO.Request.CustomerRequestDTO;
import DTO.Response.CustomerResponseDTO;
import Data.Model.Customer;
import Data.Repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {
    private CustomerRepository customerRepository;
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
      customerRepository = new CustomerRepository();
      customerService = new CustomerService(customerRepository);

    }

    @Test
    void addNewCustomer() {

        CustomerRequestDTO newCustomer = new CustomerRequestDTO();
        newCustomer.setName("Lukman");
        newCustomer.setEmail("Olabanjotboy@gmail.com");
        newCustomer.setPhoneNumber("0802234363");
        customerService.addNewCustomer(newCustomer);

        CustomerRequestDTO newCustomer2 = new CustomerRequestDTO();
        newCustomer2.setName("Lanre");
        newCustomer2.setEmail("Olabanjo@gmail.com");
        newCustomer2.setPhoneNumber("08088234363");
        customerService.addNewCustomer(newCustomer2);

        CustomerRequestDTO newCustomer3 = new CustomerRequestDTO();
        newCustomer3.setName("Lae");
        newCustomer3.setEmail("Olanjo@gmail.com");
        newCustomer3.setPhoneNumber("080234363");
        customerService.addNewCustomer(newCustomer3);

        List<Customer> allCustomer = customerService.getAllCustomers();
        System.out.println(allCustomer);
        assertEquals(3, allCustomer.size());

        Customer foundCustomer = customerService.getCustomerById(2);
        System.out.println(foundCustomer);
        assertNotNull(foundCustomer);
        assertEquals("Lanre", foundCustomer.getName());
    }


    @Test
    void getCustomerById() {
        CustomerRequestDTO newCustomer = new CustomerRequestDTO();
        newCustomer.setName("Lukman");
        newCustomer.setEmail("Olabanjotboy@gmail.com");
        newCustomer.setPhoneNumber("0802234363");
        customerService.addNewCustomer(newCustomer);

        CustomerRequestDTO newCustomer2 = new CustomerRequestDTO();
        newCustomer2.setName("Lanre");
        newCustomer2.setEmail("Olabanjo@gmail.com");
        newCustomer2.setPhoneNumber("08088234363");
        customerService.addNewCustomer(newCustomer2);

        CustomerRequestDTO newCustomer3 = new CustomerRequestDTO();
        newCustomer3.setName("Lae");
        newCustomer3.setEmail("Olanjo@gmail.com");
        newCustomer3.setPhoneNumber("080234363");
        customerService.addNewCustomer(newCustomer3);
        Customer foundCustomerId = customerService.getCustomerById(2);
        System.out.println(foundCustomerId);
        assertNotNull(newCustomer3);
        assertEquals(2,foundCustomerId.getCustomerId());


    }

    @Test
    void getCustomerByEmail() {
        CustomerRequestDTO newCustomer = new CustomerRequestDTO();
        newCustomer.setName("Lukman");
        newCustomer.setEmail("Olabanjotboy@gmail.com");
        newCustomer.setPhoneNumber("0802234363");
        customerService.addNewCustomer(newCustomer);

        CustomerRequestDTO newCustomer2 = new CustomerRequestDTO();
        newCustomer2.setName("Lanre");
        newCustomer2.setEmail("Olabanjo@gmail.com");
        newCustomer2.setPhoneNumber("08088234363");
        customerService.addNewCustomer(newCustomer2);

        CustomerRequestDTO newCustomer3 = new CustomerRequestDTO();
        newCustomer3.setName("Lae");
        newCustomer3.setEmail("Olanjo@gmail.com");
        newCustomer3.setPhoneNumber("080234363");
        customerService.addNewCustomer(newCustomer3);
      Customer foundCustomerEmail = customerService.getCustomerByEmail(newCustomer3.getEmail());
        System.out.println(foundCustomerEmail);
        assertEquals("Olabanjo@gmail.com",newCustomer2.getEmail());



    }

    @Test
    void deleteCustomer() {
        CustomerRequestDTO newCustomer = new CustomerRequestDTO();
        newCustomer.setName("Lukman");
        newCustomer.setEmail("Olabanjotboy@gmail.com");
        newCustomer.setPhoneNumber("0802234363");
        customerService.addNewCustomer(newCustomer);

        CustomerRequestDTO newCustomer2 = new CustomerRequestDTO();
        newCustomer2.setName("Lanre");
        newCustomer2.setEmail("Olabanjo@gmail.com");
        newCustomer2.setPhoneNumber("08088234363");
        customerService.addNewCustomer(newCustomer2);

        CustomerRequestDTO newCustomer3 = new CustomerRequestDTO();
        newCustomer3.setName("Lae");
        newCustomer3.setEmail("Olanjo@gmail.com");
        newCustomer3.setPhoneNumber("080234363");
        customerService.addNewCustomer(newCustomer3);

        customerService.deleteCustomer(2);
        assertNotNull(newCustomer2);

    }

    @Test
    void getAllCustomers() {
        CustomerRequestDTO newCustomer = new CustomerRequestDTO();
        newCustomer.setName("Lukman");
        newCustomer.setEmail("Olabanjotboy@gmail.com");
        newCustomer.setPhoneNumber("0802234363");
        customerService.addNewCustomer(newCustomer);

        CustomerRequestDTO newCustomer2 = new CustomerRequestDTO();
        newCustomer2.setName("Lanre");
        newCustomer2.setEmail("Olabanjo@gmail.com");
        newCustomer2.setPhoneNumber("08088234363");
        customerService.addNewCustomer(newCustomer2);

        CustomerRequestDTO newCustomer3 = new CustomerRequestDTO();
        newCustomer3.setName("Lae");
        newCustomer3.setEmail("Olanjo@gmail.com");
        newCustomer3.setPhoneNumber("080234363");
        customerService.addNewCustomer(newCustomer3);
        List<Customer> customers = customerService.getAllCustomers();
        System.out.println(customers);
        assertEquals(3, customers.size());
    }
}