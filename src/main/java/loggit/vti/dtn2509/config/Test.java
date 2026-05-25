package loggit.vti.dtn2509.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Test {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("123456"));
        // $2a$10$hq9D14Jmv9KyZgsPBepiuOIC9rFPq7RiwKflZq/8.lywfM.uBNZZm
    }
}
