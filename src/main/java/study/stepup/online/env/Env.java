package study.stepup.online.env;

import org.aeonbits.owner.ConfigFactory;
import study.stepup.online.env.config.DBConfig;


public final class Env {
    public static class DB {
        public static final DBConfig DB_CONFIG = ConfigFactory.create(DBConfig.class);
    }
}
