package dependencyInversion.example.nodip;


public class DataServiceNoDIP {
    private RepositorySQLNoDIP repository;

    public DataServiceNoDIP(RepositorySQLNoDIP repository) {
        this.repository = repository;
    }

    public void saveData(String data) {
        repository.save(data);
    }
}
