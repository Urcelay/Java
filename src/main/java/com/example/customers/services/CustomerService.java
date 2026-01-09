package com.example.customers.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.customers.entities.Customer;
//esta clase recibe peticiones del usuario http
//@Restcontroller devuelve datos json
//controller vistas html
@RestController //significa que va a recibir peticiones http y devolver datos JSON o texto
public class CustomerService {
    
    private List<Customer> list=new ArrayList<>();

    public CustomerService(){

        Customer c = new Customer();
        c.setId(107);
        c.setFirstname("Lucas");    
        c.setLastname("Urcelay");
        c.setEmail("fer@gmail.com");
        c.setAddress("holaxdd");
        list.add(c);

        Customer c2 = new Customer();
        c2.setId(108);
        c2.setFirstname("fer");
        c2.setLastname("moreno");
        c2.setEmail("urcelay@gmail.com");
        c2.setAddress("noxdd");
        list.add(c2);
    }

    @GetMapping("/prueba") //ruta para devolver esto
    public String prueba(){
        return "hola mundo";
    }

    @GetMapping("/customer/{id}")
    public Customer getCustomer(@PathVariable Integer id){//PathVariable variable en la URL
        for(Customer customer: list){ //por cada elemento(Customer) que haya dentro de la lista (list) guardalo temporalmente en la variable customer
            if(customer.getId()==id){
                return customer;
            }
        }
        return null;
    }
 
    @GetMapping("/customer")//dame todos los clientes
    public List<Customer> getAllCustomers(){
        return list;
    }

    @DeleteMapping("/customer/{id}")//eliminar cliente
    public void removeCustomer(@PathVariable Integer id){//eliminar clientes
        for (Customer customer: list){
            if(customer.getId()==id){
                list.remove(customer);
                break;
            }
        }
    }

    @PostMapping("/customer")//agregar cliente
    public void addCustomer(@RequestBody Customer customer){
        list.add(customer);
    }

    @PutMapping("/customer/{id}")//actualizar cliente
    public void updateCustomer(@PathVariable Integer id, @RequestBody Customer updateCustomer){
        for (Customer customer: list){
            if(customer.getId()==id){
                list.remove(customer);
                list.add(updateCustomer);
                break;       
        }
    }
}

    @GetMapping("/customer/search")
    public List<Customer> searchCustomer(@RequestParam(name= "email", required=false) String email,
                                    @RequestParam(name="address", required=false) String address) {

        List<Customer> searchResult = new ArrayList<>();

        if(email != null){
            for(Customer customer:list){
                if(customer.getEmail().contains(email)){
                    searchResult.add(customer);
            }
        }
    }
        if(address != null){
            for(Customer customer:list){
                if(customer.getAddress().contains(address)){
                    searchResult.add(customer);
            }
        }
    } 
    return searchResult;
    


    }
}