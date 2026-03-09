package med.voll.web_application;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebApplication {

	public static void main(String[] args) {



        Dotenv dotenv = Dotenv.configure()
                .directory(System.getProperty("user.dir"))
                .load();

        System.out.println("EMAIL_USERNAME = " + dotenv.get("EMAIL_USERNAME"));
        System.out.println("EMAIL_PASSWORD = " + dotenv.get("EMAIL_PASSWORD"));

        System.setProperty("EMAIL_USERNAME", dotenv.get("EMAIL_USERNAME"));
        System.setProperty("EMAIL_PASSWORD", dotenv.get("EMAIL_PASSWORD"));;

        SpringApplication.run(WebApplication.class, args);
	}

}
