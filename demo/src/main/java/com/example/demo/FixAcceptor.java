package com.example.demo;

import org.springframework.stereotype.Component;
import quickfix.*;

import java.util.Timer;
import java.util.TimerTask;

@Component
public class FixAcceptor implements Application {

    private SessionID sessionID;

    @Override
    public void onLogon(SessionID sessionID) {
        this.sessionID = sessionID;
        System.out.println("Client connected: " + sessionID);

        // Send test FIX message after 2 seconds
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                sendTradeMessage();
            }
        }, 2000);
    }

    private void sendTradeMessage() {
        try {
            Message msg = new Message();

            // Header 35=AE (Trade Capture)
            msg.getHeader().setString(35, "AE");

            // Sample FIX tags
            msg.setString(55, "BRN");    // Symbol
            msg.setString(31, "75.25");  // LastPx
            msg.setString(32, "5");      // LastQty

            System.out.println("Sending FIX Trade...");
            Session.sendToTarget(msg, sessionID);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override public void onLogout(SessionID sessionID) { }
    @Override public void onCreate(SessionID sessionID) { }
    @Override public void toAdmin(Message message, SessionID sessionID) { }
    @Override public void fromAdmin(Message message, SessionID sessionID) { }
    @Override public void toApp(Message message, SessionID sessionID) { }
    @Override public void fromApp(Message message, SessionID sessionID) { }
}
