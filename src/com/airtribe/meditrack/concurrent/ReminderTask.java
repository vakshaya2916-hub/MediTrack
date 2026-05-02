package com.airtribe.meditrack.concurrent;

import java.util.TimerTask;
import java.util.logging.Logger;

public class ReminderTask extends TimerTask {

    private static final Logger log = Logger.getLogger("Reminder");

    public void run() {
        log.info("Reminder triggered!");
    }
}