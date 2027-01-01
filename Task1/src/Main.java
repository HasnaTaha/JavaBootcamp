import com.core.Logger;
import com.core.notification.NotificationService;
import com.core.user.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//    NotificationService email = context.getBean("EmailBean" , NotificationService.class);
//    email.send("hello");


//        UserService user = context.getBean("userService", UserService.class);
//        user.notifyUser();

        UserService user1 = context.getBean("userService", UserService.class);
        UserService user2 = context.getBean("userService", UserService.class);
        if (user1 == user2) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
        ((ClassPathXmlApplicationContext) context).close();

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println(logger1 == logger2);


    }
}
