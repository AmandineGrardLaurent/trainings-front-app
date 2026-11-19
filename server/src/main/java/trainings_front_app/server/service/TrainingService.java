package trainings_front_app.server.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import trainings_front_app.server.entities.Training;
import trainings_front_app.server.repository.TrainingRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TrainingService {

  private final TrainingRepository trainingRepository;

  public TrainingService(TrainingRepository trainingRepository) {
    this.trainingRepository = trainingRepository;
  }

  public List<Training> findAll() {
    return trainingRepository.findAll();
  }

  public Optional<Training> findById(Long id) {
    return trainingRepository.findById(id);
  }

  @Transactional
  public Training create(Training training) {
    return trainingRepository.save(training);
  }

  @Transactional
  public Optional<Training> update(Long id, Training updatedTraining) {
    return trainingRepository.findById(id).map(currentTraining -> {
      currentTraining.setDescription(updatedTraining.getDescription());
      currentTraining.setName(updatedTraining.getName());
      currentTraining.setPrice(updatedTraining.getPrice());
      currentTraining.setQuantity(updatedTraining.getQuantity());

      return trainingRepository.save(currentTraining);
    });
  }

  @Transactional
  public boolean deleteById(Long id) {
    if (trainingRepository.existsById(id)) {
      trainingRepository.deleteById(id);
      return true;
    } else return false;
  }
}
