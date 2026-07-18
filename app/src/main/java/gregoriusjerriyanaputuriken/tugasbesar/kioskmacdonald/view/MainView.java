package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.view;

public interface MainView {
    void displayMainMenu();
    void showShutdownMessage();
    void showInvalidChoiceMessage();
    int getIntInput(String prompt);
}