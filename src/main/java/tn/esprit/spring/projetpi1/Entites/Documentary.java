package tn.esprit.spring.projetpi1.Entites;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
@AllArgsConstructor @NoArgsConstructor
public class Documentary extends Contenu {

    String theme;
}

