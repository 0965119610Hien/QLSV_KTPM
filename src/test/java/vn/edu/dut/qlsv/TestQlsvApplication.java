package vn.edu.dut.qlsv;

import org.springframework.boot.SpringApplication;

public class TestQlsvApplication {

	public static void main(String[] args) {
		SpringApplication.from(QlsvApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
