package org.techcoder;


import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.techcoder.config.WebConfig;

import java.io.File;

public class Main {
    public static void main(String[] args) throws LifecycleException {

        //Boiller plate code

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        String contextPath = "";
        String baseDoc = new File("src/main/webapp")
                .getAbsolutePath();
        Context context = tomcat.addContext(contextPath, baseDoc);

        //Ioc Container start
        AnnotationConfigWebApplicationContext springContext =
                new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class);

        //Dispatcher Srvlet
        DispatcherServlet dispatcherServlet =
                new DispatcherServlet(springContext);

        Tomcat.addServlet(
                context, "dispatcherServlet", dispatcherServlet);

        context.addServletMapping("/", "dispatcherServlet");

        tomcat.start();

        System.out.println("Tomcat started on port 8080");

        //keep runing tomcat
        tomcat.getServer().await();

    }
}