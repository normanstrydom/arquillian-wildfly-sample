package za.co.felixsol;

import jakarta.ejb.Local;

@Local
public interface HelloService {
    
    String sayHello(String name);

}
