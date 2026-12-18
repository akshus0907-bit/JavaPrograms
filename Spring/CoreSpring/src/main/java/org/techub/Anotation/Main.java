package org.techub.Anotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        InsuranceController controller =
                context.getBean(InsuranceController.class);

        controller.showPolicy();

        context.close();
    }
}