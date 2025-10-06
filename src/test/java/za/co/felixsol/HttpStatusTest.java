package za.co.felixsol;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class HttpStatusTest {
    
    @Test
    public void testFelixsolUrlReturns200() throws Exception {
	try (CloseableHttpClient client = HttpClients.createDefault()) {
	    HttpGet request = new HttpGet("http://www.felixsol.co.za");
	    try (CloseableHttpResponse response = client.execute(request)) {
		int statusCode = response.getStatusLine().getStatusCode();
		Assertions.assertEquals(200, statusCode);
	    }
	}
    }
    
}
