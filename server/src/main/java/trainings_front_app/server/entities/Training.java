package trainings_front_app.server.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Table(name = "training")
public class Training {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;


  private String name;
  private String description;
  private double price;
  private int quantity;

}
