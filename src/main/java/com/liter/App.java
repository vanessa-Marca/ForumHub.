package com.liter;

public class App {
  public static void main(String[] args) {
    System.out.println("Hello World!");
  }
}

package com.liter.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ForumHubApplication {
  public static void main(String[] args) {
    SpringApplication.run(ForumHubApplication.class, args);
  }
}
