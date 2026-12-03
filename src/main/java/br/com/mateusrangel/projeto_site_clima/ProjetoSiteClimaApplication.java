package br.com.mateusrangel.projeto_site_clima;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan 
public class ProjetoSiteClimaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoSiteClimaApplication.class, args);
	}

}
