package tech.hub.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import tech.hub.model.Register;

@Repository
public class RegRepo  {

	@Autowired
	JdbcTemplate template;
	
	public int save(Register reg)
	{
		String sql =  "insert into register (name,email,contact) values(?,?,?)";
		
		 return template.update(
	                sql,
	                reg.getName(),
	                reg.getEmail(),
	                reg.getContact()
	        ); 
	}
}
