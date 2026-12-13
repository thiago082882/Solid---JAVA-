package dependencyInversion.example.dip;

public class DataService {
    private Repository repository;

    public DataService(Repository repository) {
        this.repository = repository;
    }

    public void saveData(String data) {
        repository.save(data);
    }
}
