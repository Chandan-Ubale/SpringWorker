package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import quickfix.*;

@SpringBootApplication
public class FixServerApplication {

    public static void main(String[] args) throws Exception {

        SpringApplication.run(FixServerApplication.class, args);
        System.out.println("Starting FIX Acceptor...");

        // Load FIX configuration file
        SessionSettings settings = new SessionSettings("application.cfg");

        Application app = new FixAcceptor();
        MessageStoreFactory storeFactory = new FileStoreFactory(settings);
        LogFactory logFactory = new FileLogFactory(settings);

        // FIX 4.4 Message Factory
        MessageFactory messageFactory = new quickfix.fix44.MessageFactory();

        // IMPORTANT: Correct constructor order for your QuickFIX/J version
        Acceptor acceptor = new SocketAcceptor(
                app,
                storeFactory,
                settings,
                logFactory,       // 4th argument = LogFactory
                messageFactory    // 5th argument = MessageFactory
        );

        acceptor.start();
        System.out.println("FIX Acceptor started on port 5001");
    }
}
