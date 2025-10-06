package za.co.felixsol;

import jakarta.ejb.Stateless;

@Stateless
public class HelloServiceBean implements HelloService {

    @Override
    public String sayHello(String name) {
	return "Hello, " + name + "!";
    }

}
