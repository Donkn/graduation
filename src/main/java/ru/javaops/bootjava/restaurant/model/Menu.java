package ru.javaops.bootjava.restaurant.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import ru.javaops.bootjava.common.model.NamedEntity;

@Entity
@Table(name = "menu")
@Getter
@Setter
@NoArgsConstructor ( access = AccessLevel.PROTECTED)
public class Menu extends NamedEntity {


    @JoinColumn(name = "meals_id", nullable = false)
    @OneToOne(fetch = FetchType.LAZY)
    @NotNull
    private Meal meal;

}
