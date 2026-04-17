package testingfx.testingfx;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

class ViewMvcTest extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/testingfx/testingfx/View.fxml"));
        stage.setScene(new Scene(root));
        stage.show();
    }

    @BeforeEach
    void clearFields() {
        // Keep each test independent so typing from one does not leak to another.
        TextField first = lookup("#firstNumberField").queryAs(TextField.class);
        TextField second = lookup("#secondNumberField").queryAs(TextField.class);
        TextField result = lookup("#resultField").queryAs(TextField.class);

        interact(() -> {
            first.clear();
            second.clear();
            result.clear();
        });
    }

    @Test
    void clickingButtonConcatenatesTwoValues() {
        // Main user flow: type two values and press the button.
        clickOn("#firstNumberField").write("12");
        clickOn("#secondNumberField").write("34");

        clickOn("Concatenate");

        TextField result = lookup("#resultField").queryAs(TextField.class);
        assertThat(result.getText()).isEqualTo("1234");
    }

    @Test
    void emptyFieldsGiveEmptyResult() {
        clickOn("Concatenate");

        TextField result = lookup("#resultField").queryAs(TextField.class);
        assertThat(result.getText()).isEqualTo("");
    }

    @Test
    void spacesAndSymbolsAreKept() {
        clickOn("#firstNumberField").write(" a+");
        clickOn("#secondNumberField").write("b! ");

        clickOn("Concatenate");

        TextField result = lookup("#resultField").queryAs(TextField.class);
        assertThat(result.getText()).isEqualTo(" a+b! ");
    }

    @Test
    void resultFieldIsReadOnlyForUser() {
        // Result should be controlled by controller logic only.
        TextField result = lookup("#resultField").queryAs(TextField.class);

        assertThat(result.isEditable()).isFalse();
    }
}