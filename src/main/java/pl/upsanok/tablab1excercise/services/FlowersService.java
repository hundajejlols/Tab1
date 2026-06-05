package pl.upsanok.tablab1excercise.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import pl.upsanok.tablab1excercise.Flower;
import pl.upsanok.tablab1excercise.entities.FlowerEntity;
import pl.upsanok.tablab1excercise.entities.UserEntity;
import pl.upsanok.tablab1excercise.repositories.FlowersRepository;
import pl.upsanok.tablab1excercise.repositories.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class FlowersService {

    private FlowersRepository flowersRepository;
    private UserRepository userRepository;

    // Krok 9a: Zwraca wszystkie kwiaty ze zmianą typu
    public List<Flower> getAllFlowers() {
        return flowersRepository.findAll().stream()
                .map(entity -> new Flower(entity.getId(), entity.getName()))
                .collect(Collectors.toList());
    }

    // Krok 9b: Zwraca ulubiony kwiat, a jeśli go nie ma - pusty obiekt Flower
    public Flower getFavouriteFlowerForUser(String userName) {
        return userRepository.findAll().stream()
                .filter(user -> user.getUserName().equals(userName))
                .findFirst()
                .map(user -> flowersRepository.findById(user.getFlowerId())
                        .map(f -> new Flower(f.getId(), f.getName()))
                        .orElse(new Flower()))
                .orElse(new Flower());
    }

    // Krok 9c: Zapisuje ulubiony kwiat i aktualizuje usera lub tworzy nowego
    public boolean saveFavouriteFlowerFor(String userName, String flowerName) {
        FlowerEntity flower = flowersRepository.findAll().stream()
                .filter(f -> f.getName().equals(flowerName))
                .findFirst()
                .orElse(null);

        if (flower == null) {
            return false;
        }

        UserEntity user = userRepository.findAll().stream()
                .filter(u -> u.getUserName().equals(userName))
                .findFirst()
                .orElse(null);

        if (user != null) {
            user.setFlowerId(flower.getId());
            userRepository.save(user);
        } else {
            UserEntity newUser = new UserEntity();
            newUser.setUserName(userName);
            newUser.setFlowerId(flower.getId());
            userRepository.save(newUser);
        }
        return true;
    }
}