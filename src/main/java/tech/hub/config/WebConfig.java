package tech.hub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.*;

@Configuration
@ComponentScan(basePackages = {"tech.hub"})
@EnableWebMvc
public class WebConfig {

	@Bean(name ="resolver")
	public InternalResourceViewResolver viewResolver()
	{
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setPrefix("/WEB-INF/views/");
		resolver.setSuffix(".jsp");
		return resolver;  
	}
	
	@Bean(name="dataSource")
	public DriverManagerDataSource dataSource()
	{
	    DriverManagerDataSource ds = new DriverManagerDataSource();
	    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
	    ds.setUrl("jdbc:mysql://localhost:3306/aug2025");
	    ds.setUsername("root");
	    ds.setPassword("AtulPatil@2002");

	    return ds;
	}	
	
	@Bean(name="template")
	public JdbcTemplate template()
	{
	    return new JdbcTemplate(this.dataSource());   
	}  
}
