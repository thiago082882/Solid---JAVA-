package dependencyInversion.example.dip;

public class RepositoryFirebase implements Repository {

    @Override
    public void save(String data) {
        System.out.println("Salvando no Firestore: " + data);
    }
}