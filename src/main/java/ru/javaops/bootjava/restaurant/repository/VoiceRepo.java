package ru.javaops.bootjava.restaurant.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ru.javaops.bootjava.common.BaseRepository;
import ru.javaops.bootjava.restaurant.model.Voice;

import java.time.LocalDateTime;
import java.util.Optional;

@Transactional(readOnly = true)
public interface VoiceRepo extends BaseRepository<Voice> {

    @Query("SELECT v FROM Voice v WHERE v.user.id =:userId " +
            "AND v.dateTime >= :startDate AND v.dateTime < :endDate ORDER BY v.dateTime DESC")
    Optional<Voice> findVoice(@Param("userId") int userId,
                            @Param("startDate") LocalDateTime startDate,
                            @Param("endDate") LocalDateTime endDate);
}
