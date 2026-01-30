package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);
      
      userService.add(new User("Иван", "Петров", "ivan.petrov@email.com", new Car("BMW 320i", 3)));
      userService.add(new User("Мария", "Сидорова", "maria.sidorova@email.com", new Car("BMW 330i", 3)));
      userService.add(new User("Алексей", "Иванов", "alex.ivanov@email.com", new Car("BMW 530d", 5)));
      userService.add(new User("Елена", "Козлова", "elena.kozlova@email.com", new Car("BMW 540i", 5)));
      userService.add(new User("Дмитрий", "Смирнов", "dmitry.sm@mail.ru", new Car("Toyota Camry 2.5", 7)));
      
      List<User> users = userService.listUsers();
      users.forEach(System.out::println);
      
      context.close();
   }
}
