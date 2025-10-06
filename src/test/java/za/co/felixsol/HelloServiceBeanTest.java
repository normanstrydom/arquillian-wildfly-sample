package za.co.felixsol;

import java.io.File;
import java.util.logging.Logger;

import org.jboss.arquillian.container.test.api.ContainerController;
import org.jboss.arquillian.container.test.api.Deployment;
import org.jboss.arquillian.container.test.api.OperateOnDeployment;
import org.jboss.arquillian.container.test.api.TargetsContainer;
import org.jboss.arquillian.junit5.ArquillianExtension;
import org.jboss.arquillian.test.api.ArquillianResource;
import org.jboss.shrinkwrap.api.ShrinkWrap;
import org.jboss.shrinkwrap.api.exporter.ZipExporter;
import org.jboss.shrinkwrap.api.spec.WebArchive;
import org.jboss.shrinkwrap.resolver.api.maven.Maven;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;

import jakarta.ejb.EJB;

@ExtendWith(ArquillianExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class HelloServiceBeanTest {
	
	private static final Logger LOGGER = Logger.getLogger(HelloServiceBeanTest.class.getName());

	@ArquillianResource
	ContainerController controller;

	@EJB
	HelloService helloService;
	
	private static final Class<?> CLASS = HelloServiceBeanTest.class;
	private static final String DEPLOYMENT_NAME = "HelloServiceBeanTest";


	@Deployment(name = DEPLOYMENT_NAME)
	@TargetsContainer(Environment.ARCHIVE_DEPLOYMENT_CONTAINER)
	public static WebArchive createDeployment() {
		File[] protocalServets = Maven.configureResolver()
				.fromFile("src/test/resources/maven-settings.xml")
				.resolve("org.jboss.arquillian.protocol:arquillian-protocol-servlet-jakarta:10.0.0.Final")
				.withTransitivity().asFile();

		WebArchive archive = ShrinkWrap.create(WebArchive.class)
				.addAsLibraries(protocalServets)
				.addClasses(HelloService.class, HelloServiceBean.class)
				.addAsManifestResource("beans.xml", "beans.xml");

		archive.as(ZipExporter.class).exportTo(new File("target/" + CLASS.getSimpleName() + ".war"), true);

		return archive;
	}

	@Test
	@Order(1)
	@OperateOnDeployment(DEPLOYMENT_NAME)
	@TargetsContainer(Environment.TESTS_CONTAINER)
	public void testSayHello() {
		String result = helloService.sayHello("World");
		LOGGER.info("Result from helloService.sayHello: " + result);
		Assertions.assertEquals("Hello, World!", result);
	}
	
}