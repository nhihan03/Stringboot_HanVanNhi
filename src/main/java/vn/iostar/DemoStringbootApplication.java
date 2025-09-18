package vn.iostar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

@SpringBootApplication
public class DemoStringbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoStringbootApplication.class, args);
	}

	@Bean

	public InternalResourceViewResolver viewResolver() {

		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();

		viewResolver.setViewClass(JstlView.class);

		viewResolver.setPrefix("/WEB-INF/views/");

		viewResolver.setSuffix(".jsp");

		return viewResolver;
	}

}
//@SpringBootApplication(scanBasePackages = {"vn.iostar.Controller"})


//@ComponentScan
