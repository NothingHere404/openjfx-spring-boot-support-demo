
# 混淆
-dontusemixedcaseclassnames
-allowaccessmodification

-dontpreverify

#对异常、注解信息予以保留
-keepattributes *Annotation*

-keep @io.gitee.n__n.openjfx.spring.support.annotation.UIFxmlView class * {}
-keep @io.gitee.n__n.openjfx.spring.support.annotation.UIFxmlViewModel class * {}
-keep @io.gitee.n__n.openjfx.spring.support.annotation.UIFxmlController class * {}
-keep @org.springframework.stereotype.Service class * {}
-keep @org.springframework.boot.autoconfigure.SpringBootApplication class * {}
-keep @org.springframework.web.bind.annotation.RestController class * {}
-keep @org.springframework.stereotype.Controller class * {}
-keep @org.springframework.stereotype.Component class * {}
-keep @org.springframework.stereotype.Service class * {}
-keep @com.baomidou.mybatisplus.annotation.TableName class * {}
-keep @org.apache.ibatis.annotations.Mapper interface * {*;}

-keepclasseswithmembernames class * {
    native <methods>;
}

#忽略warn消息
-ignorewarnings
#打印配置信息
-printconfiguration
