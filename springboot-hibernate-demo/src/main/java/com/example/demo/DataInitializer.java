package com.example.demo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Customer;
import com.example.demo.entity.Employee;
import com.example.demo.entity.ProductDetail;
import com.example.demo.entity.UserLogin;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.ProductDetailRepository;
import com.example.demo.repository.UserLoginRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final UserLoginRepository userLoginRepository;
    private final ProductDetailRepository productDetailRepository;
    private final CustomerRepository customerRepository;


    @Override
    public void run(String... args) {}
    
    public void run1(String... args) {
    	/**
    	 * Employees Data
    	 */
        List<Employee> employees = List.of(
            Employee.builder()
                .firstName("Arjun").lastName("Kumar")
                .email("arjun.kumar@example.com")
                .department("Engineering").salary(95000.0).build(),

            Employee.builder()
                .firstName("Priya").lastName("Sharma")
                .email("priya.sharma@example.com")
                .department("Engineering").salary(88000.0).build(),

            Employee.builder()
                .firstName("Ravi").lastName("Patel")
                .email("ravi.patel@example.com")
                .department("Marketing").salary(72000.0).build(),

            Employee.builder()
                .firstName("Ananya").lastName("Singh")
                .email("ananya.singh@example.com")
                .department("HR").salary(65000.0).build(),

            Employee.builder()
                .firstName("Vikram").lastName("Nair")
                .email("vikram.nair@example.com")
                .department("Engineering").salary(105000.0).build(),
            Employee.builder()
            .firstName("Mohamed").lastName("Marzuk")
            .email("Mohamed-Marzuk-e@example.com")
            .department("Engineering").salary(105000.0).build(),
            
            Employee.builder()
            .firstName("Mohamed").lastName("Aseemullah")
            .email("Mohamed-Aseemullah@example.com")
            .department("Engineering").salary(105000.0).build(),
            
            Employee.builder()
            .firstName("Mohamed").lastName("Sabirulla")
            .email("Mohamed-Sabirulla@example.com")
            .department("Engineering").salary(105000.0).build()
        );
        /**
         * User Login Data
         */
        List<UserLogin> userLogins = List.of(
        		
        		UserLogin.builder()
                .loginId("marzuk")
                .password("password")
                .status("ACTIVE")
                .remarks("initialize data").build(),
                UserLogin.builder()
                .loginId("aseemullah")
                .password("password123")
                .status("ACTIVE")
                .remarks("initialize data").build(),
                UserLogin.builder()
                .loginId("sabir")
                .password("password123!")
                .status("ACTIVE")
                .remarks("initialize data").build()
        );
        
/**
 * Product Detail Data
 */
        List<ProductDetail> productDetails = List.of(
        		ProductDetail.builder()
        		.name("Horlicks")
        		.description("Horlicks Sweet")
        		.barcode("IN23456")
        		.packageType("Bottle")
        		.packageDate(LocalDateTime.now())
        		.expiryDate(LocalDateTime.now().plusDays(365))
        		.remarks("Super good suplement drinks").build(),
        		ProductDetail.builder()
        		.name("Ovaltine")
        		.description("Ovaltine super Sweet")
        		.barcode("AUS453456")
        		.packageType("Bottle")
        		.packageDate(LocalDateTime.now())
        		.expiryDate(LocalDateTime.now().plusDays(365))
        		.remarks("Super good suplement drinks").build()
        		
        );
        
        List<Customer> customerlists = List.of(
        		Customer.builder()
        		.firstName("Mohamed")
        		.lastName("Marzuk")
        		.email("marzuk@gmqil.com")
        		.Address("chennai")
        		.pinCode("609108")
        		.country("india")
        		.phone("132456376")
        		.remarks("Good").build()
        		
        );
        employeeRepository.saveAll(employees);
        userLoginRepository.saveAll(userLogins);
        productDetailRepository.saveAll(productDetails);
        customerRepository.saveAll(customerlists);
        log.info("✅ Sample data loaded: {} employees", employees.size());
    }
}
