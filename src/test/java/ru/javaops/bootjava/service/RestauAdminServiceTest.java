package ru.javaops.bootjava.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import ru.javaops.bootjava.restaurant.model.Menu;
import ru.javaops.bootjava.restaurant.model.Restaurant;
import ru.javaops.bootjava.restaurant.service.AdminRestauService;

import java.time.LocalDate;

public class RestauAdminServiceTest extends AbstractServiceTest {


    static int restauId = 2;
    static int menuId = 2;
    static String restauName = "Джуманджи";
    static String menuName = "Миссури";
    static int price = 400;
    static LocalDate date = LocalDate.now();

    Restaurant restaurant = new Restaurant(null, restauName);


    Menu menu = new Menu(null, menuName, price, restaurant, date);

    @Autowired
    protected AdminRestauService service;

    @Test
    void create() {
        service.create(restauId, menu);
    }

    @Test
    void get() {
        Menu actual = service.get(menuId, restauId);
    }

    @Test
    void update() {
        menu.setId(menuId);
        service.update(restauId, menu);
    }

    @Test
    void delete() {
        service.deletee(menuId, restauId);
    }

    @Test
    void getAll(){
        System.out.println(service.getAll(restauId));
    }
}
