package dependencyInversion.example.nodip;

public class RepositoryFirebaseNoDIP {

    public void save(String data) {
        System.out.println("Salvando no Firestore: " + data);
    }
}