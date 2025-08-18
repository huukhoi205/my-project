package fa.training.utils;

import org.apache.log4j.Logger;

public class LogFactory {
    public static Logger getLogger() {
        return Logger.getLogger(LogFactory.class);
    }
    public static Logger getLogger(String name) {
        return Logger.getLogger(name);
    }
}