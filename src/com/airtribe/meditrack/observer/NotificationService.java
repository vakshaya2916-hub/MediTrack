package com.airtribe.meditrack.observer;

import java.util.logging.Logger;

public class NotificationService implements Observer {

    private static final Logger log = Logger.getLogger("Notification");

    public void update(String msg) {
        log.info("Notification: " + msg);
    }
}