package io.gitee.nn.jfxdemo;

import io.gitee.n__n.openjfx.spring.support.SpringBootJfxApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;

/**
 *
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/8/25
 */
@Slf4j
@SpringBootApplication
public class HelloApplication extends SpringBootJfxApplication {
    @Override
    public void onInit(@NotNull ConfigurableApplicationContext context) {
        super.onInit(context);
        // 在Spring 上下文已经初始化完成
        // 即将关闭SplashScreen
        // onStart方法运行前调用
        // 在这里进行初始化操作
    }

    @Override
    public void onStart(Stage stage, ConfigurableApplicationContext context) {
        // SplashScreen已经关闭,开始启动主界面
        // Spring 上下文已经初始化完成
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            fxmlLoader.setControllerFactory(context::getBean);
            stage.setScene(new Scene(fxmlLoader.load(), 800, 600));
            stage.setTitle("Hello Spring Boot Demo");
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void errorAction(@NotNull Throwable throwable) {
        // 默认的super实现是一个对话框,你可以在这里自定义错误处理逻辑
        // 在这里处理错误,例如显示一个错误对话框
        // 不要忘记调用Platform.exit()以确保应用程序正确退出
        super.errorAction(throwable);
        log.error("onStart error", throwable);
    }

    @Override
    public @NotNull Scene splashScene() {
        // 默认的启动画面是一个显示当前类路径的简单文本,和一个进度条
        // 你可以在这里自定义启动画面
        return new Scene(new StackPane(new Text("Loading...")), 300, 200);
    }
}
