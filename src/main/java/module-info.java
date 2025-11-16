module com.example.chapter4_challenge_diarymanager_demo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.chapter4_challenge_diarymanager_demo to javafx.fxml;
    exports com.example.chapter4_challenge_diarymanager_demo;
}