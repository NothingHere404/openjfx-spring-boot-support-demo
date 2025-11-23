/**
 *
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/8/25
 */
module io.gitee.nn.jfxdemo {
    requires javafx.controls;
    requires javafx.fxml;

    requires kotlin.stdlib;
    requires static lombok;
    requires org.jetbrains.annotations;
    requires org.slf4j;

    requires spring.context;
    requires spring.boot.autoconfigure;
    requires io.gitee.nn.openjfx.spring.support;
    requires de.saxsys.mvvmfx;
    requires org.apache.commons.logging;


    opens io.gitee.nn.jfxdemo to de.saxsys.mvvmfx, javafx.fxml, spring.core, spring.beans;
    exports io.gitee.nn.jfxdemo;
}
