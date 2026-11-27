package se.magnus.microservices.composite.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@ComponentScan("se.magnus")
public class ProductCompositeServiceApplication {

  @Bean
  RestTemplate restTemplate(tools.jackson.databind.json.JsonMapper mapper) {
    return new RestTemplate(java.util.List.of(new org.springframework.http.converter.json.JacksonJsonHttpMessageConverter(mapper)));
  }

  public static void main(String[] args) {
    SpringApplication.run(ProductCompositeServiceApplication.class, args);
  }

}
