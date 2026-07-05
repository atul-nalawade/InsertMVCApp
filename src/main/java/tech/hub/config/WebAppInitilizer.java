package tech.hub.config;

import org.springframework.cglib.proxy.Dispatcher; 
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class WebAppInitilizer implements WebApplicationInitializer {

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
		context.register(WebConfig.class);
		DispatcherServlet ds = new DispatcherServlet(context);
		ServletRegistration.Dynamic servlet = servletContext.addServlet("dispacher",ds);   
		
		servlet.setLoadOnStartup(1);       
		servlet.addMapping("/");                       
	}
}
