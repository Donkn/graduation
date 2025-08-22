package ru.javaops.bootjava.restaurant.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ru.javaops.bootjava.common.BaseRepository;
import ru.javaops.bootjava.common.error.NotFoundException;
import ru.javaops.bootjava.restaurant.model.Menu;
import ru.javaops.bootjava.restaurant.model.Restaurant;

import java.time.LocalDateTime;
import java.util.List;

@Transactional(readOnly = true)
public interface MenuRepository extends BaseRepository<Menu> {

    @Modifying
    @Transactional
    @Query("DELETE FROM Menu m WHERE m.id=:id AND m.restaurant.id=:restauId")
    int delete(@Param("id") int id, @Param("restauId") int restauId);

    default void deleteExisted(int id, int restauId) {
        if (delete(id, restauId) == 0) {
            throw new NotFoundException("Entity with id=" + id + " not found");
        }
    }

    @Query("SELECT m FROM Menu m WHERE m.restaurant.id=:restauId ORDER BY m.date DESC")
    List<Menu> getAll(@Param("restauId") int restauId);

    @Query("SELECT m FROM Menu m WHERE m.id=:id AND m.restaurant.id=:restauId")
    Menu get(@Param("id") int id, @Param("restauId") int restauId);

    default Menu getExisted(int id, int restauId) {
        Menu menu = get(id, restauId);
        if (menu != null) {
            return menu;
        } else throw new NotFoundException("Entity with id=" + id + " not found");
    }
}
