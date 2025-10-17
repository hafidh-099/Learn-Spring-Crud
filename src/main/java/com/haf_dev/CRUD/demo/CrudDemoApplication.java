package com.haf_dev.CRUD.demo;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
//swagger information
@OpenAPIDefinition(
      info =  @Info(
                title = "My Spring API documentation",
              description = "I learn API documentation",
              version = "v0.0.1",
      contact = @Contact(
              name = "Hafidh",
              email = "hafidhmwita30@gmail.com",
              url = "github.com/hafidh-099"
        ),
      license = @License(
              name = "Apache 2.0",
              url = "localhost:3000/myLicence"
        )
      ),
      externalDocs = @ExternalDocumentation(
              description = "This is my external spring boot documentation",
              url = "localhost:3000"
      )
)
public class CrudDemoApplication {

    @Bean
    public ModelMapper modelMapper(){
        return  new ModelMapper();
    }

	public static void main(String[] args) {
		SpringApplication.run(CrudDemoApplication.class, args);
	}

}
