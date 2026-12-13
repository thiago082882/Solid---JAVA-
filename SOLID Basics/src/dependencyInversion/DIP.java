package dependencyInversion;

import dependencyInversion.example.dip.DataService;
import dependencyInversion.example.dip.Repository;
import dependencyInversion.example.dip.RepositoryFirebase;
import dependencyInversion.example.dip.RepositorySQL;
import dependencyInversion.example.nodip.DataServiceNoDIP;
import dependencyInversion.example.nodip.RepositoryFirebaseNoDIP;
import dependencyInversion.example.nodip.RepositorySQLNoDIP;
import dependencyInversion.practice.dip.MessengerSMS;
import dependencyInversion.practice.dip.MessengerService;
import dependencyInversion.practice.dip.MessengerWA;
import dependencyInversion.practice.nodip.MessengerSMSNoDIP;
import dependencyInversion.practice.nodip.MessengerServiceNoDIP;
import dependencyInversion.practice.nodip.MessengerWANoDIP;
import utils.Utils;

public class DIP extends Utils {

    public static void main(String[] args) {

        msg("Sem DIP");

        RepositorySQLNoDIP repositorySQLNoDIP = new RepositorySQLNoDIP();
        RepositoryFirebaseNoDIP repositoryFirebaseNoDIP = new RepositoryFirebaseNoDIP();

        // DataServiceNoDIP dataServiceNoDIP = new DataServiceNoDIP(repositoryFirebaseNoDIP);
        DataServiceNoDIP dataServiceNoDIP =
                new DataServiceNoDIP(repositorySQLNoDIP);

        dataServiceNoDIP.saveData("Inserir na tabela...");

        msg("Com DIP");

        Repository repository = new RepositorySQL();
        DataService dataService = new DataService(repository);
        dataService.saveData("Inserir na tabela...");

        repository = new RepositoryFirebase();
        DataService dataServiceFirebase = new DataService(repository);
        dataServiceFirebase.saveData("Inserir JSON...");

        msg("Exercício DIP");

        msg("Sem DIP");

        MessengerSMSNoDIP messengerSMSNoDIP = new MessengerSMSNoDIP();
        MessengerWANoDIP messengerWANoDIP = new MessengerWANoDIP();

        // MessengerServiceNoDIP messengerServiceNoDIP =
        //         new MessengerServiceNoDIP(messengerWANoDIP);

        MessengerServiceNoDIP messengerServiceNoDIP =
                new MessengerServiceNoDIP(messengerSMSNoDIP);

        messengerServiceNoDIP.send("Prezado cliente...");

        msg("Com DIP");

        MessengerSMS messengerSMS = new MessengerSMS();
        MessengerService messengerServiceSMS =
                new MessengerService(messengerSMS);

        messengerServiceSMS.send("Prezado cliente...");

        MessengerWA messengerWA = new MessengerWA();
        MessengerService messengerServiceWA =
                new MessengerService(messengerWA);

        messengerServiceWA.send("Comunicado...");
    }
}