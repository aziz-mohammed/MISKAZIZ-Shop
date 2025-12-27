package ENSAJ.com.service_notification;

import org.springframework.boot.SpringApplication;
import ENSAJ.service_notification.ServiceNotificationApplication;

public class TestServiceNotificationApplication {

	public static void main(String[] args) {
		SpringApplication.from(ServiceNotificationApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
