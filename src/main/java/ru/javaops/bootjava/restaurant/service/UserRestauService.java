package ru.javaops.bootjava.restaurant.service;


import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.javaops.bootjava.restaurant.model.Restaurant;
import ru.javaops.bootjava.restaurant.model.Voice;
import ru.javaops.bootjava.restaurant.repository.RestaurantRepository;
import ru.javaops.bootjava.restaurant.repository.VoiceRepo;
import ru.javaops.bootjava.user.model.User;
import ru.javaops.bootjava.user.repository.UserRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class UserRestauService {
    private final Logger log = LoggerFactory.getLogger(getClass());
    private final VoiceRepo voiceRepo;
    private final UserRepository userRepository;
    private final RestaurantRepository restauRepository;
    private final LocalTime endVoices = LocalTime.of(11, 0);
    private final LocalDateTime curentDayVoice = LocalDateTime.of(LocalDate.now(), endVoices);

    public UserRestauService(VoiceRepo voiceRepo, UserRepository userRepository,
                             RestaurantRepository restauRepository) {
        this.voiceRepo = voiceRepo;
        this.userRepository = userRepository;
        this.restauRepository = restauRepository;
    }

    public Voice create(int userId, int restauId) {
        if (!restauRepository.existsById(restauId)) {
            throw new EntityNotFoundException("Restaurant not found");
        }
        Restaurant restaurant = restauRepository.getReferenceById(restauId);
        User user = userRepository.getReferenceById(userId);

        LocalDateTime startDay = LocalTime.now().isAfter(endVoices) ?
                curentDayVoice : curentDayVoice.minusDays(1);
        LocalDateTime endDay = startDay.plusDays(1);
        Optional<Voice> voiceExist = voiceRepo.findVoice(userId, startDay, endDay);

        if (!voiceExist.isPresent()) {
            log.info("Voit user {} for the restaurant {}", user.id(), restaurant);
            return voiceRepo.save(new Voice(null, user, LocalDateTime.now(), restaurant));
        } else voiceExist.orElseThrow().setRestaurant(restaurant);
        return voiceRepo.save(voiceExist.orElseThrow());
    }

    public Voice get(int userId, LocalDateTime startDay, LocalDateTime endDay) {
        return voiceRepo.findVoice(userId,startDay,endDay).orElseThrow(() ->
                new EntityNotFoundException("Voice not found with userId " + userId));
    };
}

