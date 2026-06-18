package com.example.studiobookingsystem;

import com.example.studiobookingsystem.gui.Dashboard;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.awt.*;

@SpringBootApplication
public class StudioBookingSystemApplication {

    public static void main(String[] args) {
        // Menggunakan Builder agar bisa menjalankan GUI di mode "Headless False"
        ConfigurableApplicationContext context = new SpringApplicationBuilder(StudioBookingSystemApplication.class)
                .headless(false)
                .run(args);

        // Memanggil GUI
        EventQueue.invokeLater(() -> {
            Dashboard gui = context.getBean(Dashboard.class);
            gui.initGui();
        });
    }
}
