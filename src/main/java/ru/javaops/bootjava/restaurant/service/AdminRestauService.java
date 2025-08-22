package ru.javaops.bootjava.restaurant.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import ru.javaops.bootjava.common.error.NotFoundException;
import ru.javaops.bootjava.restaurant.model.Menu;
import ru.javaops.bootjava.restaurant.model.Restaurant;
import ru.javaops.bootjava.restaurant.repository.MenuRepository;
import ru.javaops.bootjava.restaurant.repository.RestaurantRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class AdminRestauService {

    private final Logger log = LoggerFactory.getLogger(getClass());
    private final RestaurantRepository restaurantRepository;
    private final MenuRepository menuRepository;

    public AdminRestauService(RestaurantRepository restaurantRepository, MenuRepository menuRepository) {
        this.restaurantRepository = restaurantRepository;
        this.menuRepository = menuRepository;
    }

    public void update(int restauId, Menu menu) {
        if (create(restauId, menu) == null) {
            throw new NotFoundException("Menu id=" + menu.id() + " not found");
        }
    }

    @Transactional
    public Menu create(int restaurantId, Menu menu) {
        Assert.notNull(menu, "menu must not be null");
        if (!menu.isNew() && get(menu.getId(), restaurantId) == null) {
            return null;
        }
        Restaurant restaurant = restaurantRepository.getReferenceById(restaurantId);
        menu.setRestaurant(restaurant);
        log.info("setMenu {} for restaurant {}", menu, restaurant);
        return menuRepository.save(menu);
    }

    @Transactional
    public void deletee(int id, int restauID) {
        menuRepository.deleteExisted(id, restauID);
    }

    public Menu get(int menuId, int restauId) {
        return menuRepository.getExisted(menuId, restauId);
    }

    public List<Menu> getAll(int restauId) {
        return menuRepository.getAll(restauId);
    }
}

