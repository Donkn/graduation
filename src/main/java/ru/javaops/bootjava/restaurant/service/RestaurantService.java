package ru.javaops.bootjava.restaurant.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.javaops.bootjava.restaurant.model.Menu;
import ru.javaops.bootjava.restaurant.model.Restaurant;
import ru.javaops.bootjava.restaurant.repository.MenuRepository;
import ru.javaops.bootjava.restaurant.repository.RestaurantRepository;

@Service
public class RestaurantService {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final RestaurantRepository restaurantRepository;
    private final MenuRepository menuRepository;

    public RestaurantService(RestaurantRepository restaurantRepository, MenuRepository menuRepository) {
        this.restaurantRepository = restaurantRepository;
        this.menuRepository = menuRepository;
    }

    @Transactional
    public void setMenu(int restaurantId, int menuId) {
        Restaurant restaurant = restaurantRepository.getExisted(restaurantId);
        Menu menu = menuRepository.getReferenceById(menuId);
        log.info("setMenu {} for restaurant {}", menu, restaurant);
        restaurant.setMenu(menu);
    }

    @Transactional
    public void setVoice(int restauId, int userId) {
        Restaurant restaurant = restaurantRepository.getExisted(restauId);

    }
}
