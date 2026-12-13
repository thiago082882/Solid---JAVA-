package dependencyInversion.example.dip;

public class RepositorySQL implements Repository {

    @Override
    public void save(String data) {
        System.out.println("Salvando no SQL: " + data);
    }
}