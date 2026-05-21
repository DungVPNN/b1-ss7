package re.bt1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import re.bt1.service.TransactionService;

@SpringBootApplication
public class JwsSs7Bt1Application implements CommandLineRunner {

    @Autowired
    private TransactionService transactionService;

    public static void main(String[] args) {
        SpringApplication.run(JwsSs7Bt1Application.class, args);
    }

    @Override
    public void run(String... args) {
        transactionService.processPayment("123456", 5000);
    }
}