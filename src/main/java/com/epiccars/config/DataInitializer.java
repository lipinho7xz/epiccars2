package com.epiccars.config;

import com.epiccars.models.Car;
import com.epiccars.models.User;
import com.epiccars.repositories.CarRepository;
import com.epiccars.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(CarRepository carRepository, UserRepository userRepository,
                                   PasswordEncoder passwordEncoder) {
        return args -> {
            if(userRepository.count() == 0) {
                User admin = new User("admin", passwordEncoder.encode("admin123"), "ROLE_ADMIN");
                userRepository.save(admin);
            }

            if(carRepository.count() == 0) {
    carRepository.save(new Car("Ferrari", "488 GTB", 2020, "Vermelho", 2500000.0,
            "Esportivo", "V8", 670, 3.0,
            "Supercarro italiano icônico", "https://quatrorodas.abril.com.br/wp-content/uploads/2016/11/150203488-01.jpeg?quality=70&strip=info&w=928&w=636"));

    carRepository.save(new Car("Ferrari", "SF90 Stradale", 2023, "Vermelho Ferrari", 5500000.0,
            "Híbrido Esportivo", "V8 + 3 Motores Elétricos", 986, 2.5,
            "Supercarro híbrido com potência brutal e tecnologia de ponta.", "https://cdn.motor1.com/images/mgl/xqq24z/s1/novitec-ferrari-sf90-stradale-2022.jpg"));

    carRepository.save(new Car("Lamborghini", "Huracán STO", 2023, "Verde Mantis", 4500000.0,
            "Esportivo", "V10", 640, 3.0,
            "Versão de pista do Huracán, extremamente ágil e potente.", "https://i.ytimg.com/vi/ywVahueIhao/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLCLILwf0TWsItxmsFHHvWXnWSSFpg"));

    carRepository.save(new Car("Koenigsegg", "Jesko Absolut", 2023, "Prata Metálico", 7000000.0,
            "Hypercar", "V8 Twin Turbo", 1600, 2.6,
            "Velocidade máxima incrível, projetado para recordes mundiais.", "https://carrosbemmontados.com.br/wp-content/uploads/2023/07/Koenigsegg-Jesko-Absolut.jpg.webp"));

    carRepository.save(new Car("Pagani", "Huayra Roadster BC", 2023, "Azul Cobalto", 6500000.0,
            "Hypercar", "V12 Biturbo", 800, 2.9,
            "Combinação perfeita de arte, engenharia e desempenho extremo.", "https://i0.statig.com.br/bancodeimagens/imgalta/6t/5l/dy/6t5ldy4zuv6xcm7ob2dgewobv.jpg"));
}

        };
    }
}
