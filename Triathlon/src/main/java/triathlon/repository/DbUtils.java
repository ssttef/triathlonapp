package triathlon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbUtils {
    private Properties dbProps;
    private static final Logger logger = LogManager.getLogger();
    private Connection instance = null;

    public DbUtils(Properties props) {
        this.dbProps = props;
    }

    private Connection getNewConnection() {
        logger.info("Getting a new connection to database");
        String url = dbProps.getProperty("jdbc.url");
        Connection con = null;
        try {
            con = DriverManager.getConnection(url);
        } catch (SQLException e) {
            logger.error("Error getting connection", e);
        }
        return con;
    }

    public Connection getConnection() {
        logger.traceEntry();
        try {
            if (instance == null || instance.isClosed()) {
                instance = getNewConnection();
            }
        } catch (SQLException e) {
            logger.error("Error checking connection status", e);
        }
        return logger.traceExit(instance);
    }
}