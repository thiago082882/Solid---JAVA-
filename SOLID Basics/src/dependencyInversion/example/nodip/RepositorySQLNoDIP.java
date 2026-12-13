package dependencyInversion.example.nodip;

public class RepositorySQLNoDIP {

    public void save(String data) {
        System.out.println("Salvando no SQL: " + data);
    }
}