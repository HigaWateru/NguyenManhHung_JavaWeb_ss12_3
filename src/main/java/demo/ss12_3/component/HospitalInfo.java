package demo.ss12_3.component;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfo implements CommandLineRunner {
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(hospitalName);
        System.out.println(hotline);
    }
}
