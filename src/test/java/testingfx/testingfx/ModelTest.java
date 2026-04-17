package testingfx.testingfx;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ModelTest {

    @Test
    void concatenatesSimpleValues() {
        // Basic happy path from the assignment idea.
        Model model = new Model("12", "34");

        assertThat(model.concatenate()).isEqualTo("1234");
    }

    @Test
    void handlesEmptyStrings() {
        // Edge case: both fields blank.
        Model model = new Model("", "");

        assertThat(model.concatenate()).isEqualTo("");
    }

    @Test
    void keepsWhitespaceAsTyped() {
        Model model = new Model("  hi", " there  ");

        assertThat(model.concatenate()).isEqualTo("  hi there  ");
    }

    @Test
    void supportsSpecialCharacters() {
        Model model = new Model("#@!", "*$%");

        assertThat(model.concatenate()).isEqualTo("#@!*$%");
    }

    @Test
    void nullValuesFollowJavaStringRules() {
        // Not from GUI input, but useful to document Java behavior.
        Model model = new Model(null, "x");

        assertThat(model.concatenate()).isEqualTo("nullx");
    }

    @Test
    void longerInputStillConcatenates() {
        // Quick stress check without making this too fancy.
        String left = "a".repeat(1000);
        String right = "b".repeat(1000);
        Model model = new Model(left, right);

        assertThat(model.concatenate()).hasSize(2000).startsWith(left).endsWith(right);
    }
}