package trainings_front_app.server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import trainings_front_app.server.entities.Training;

public interface TrainingRepository extends JpaRepository<Training, Long> {
}
