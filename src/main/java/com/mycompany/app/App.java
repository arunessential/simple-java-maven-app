package com.mycompany.app;

import java.util.logging.Logger;

public class App {

    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    private static final String MESSAGE = "Hello World!";

    public static void main(String[] args) {

        LOGGER.info(MESSAGE);

    }

    public String getMessage() {
        return MESSAGE;
    }
}
