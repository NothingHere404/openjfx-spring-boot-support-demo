package io.gitee.nn.jfxdemo;

import de.saxsys.mvvmfx.FxmlView;
import io.gitee.n__n.openjfx.spring.support.annotation.UIFxmlController;
import io.gitee.n__n.openjfx.spring.support.annotation.UIFxmlView;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 *
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/8/25
 */
@UIFxmlView
public class HelloView implements FxmlView<HelloViewModel> {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
