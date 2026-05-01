package triathlon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import triathlon.model.Referee;
import java.sql.*;
import java.util.Properties;

public class RefereeDbRepository implements IRefereeRepository {

    private DbUtils dbUtils;
    private static final Logger logger = LogManager.getLogger();

    public RefereeDbRepository(Properties props) {
        logger.info("Initializing RefereeDbRepository with properties: {}", props);
        dbUtils = new DbUtils(props);
    }

    @Override
    public Referee findByUsernameAndPassword(String username, String password) {
        logger.traceEntry("finding referee with username {} and password {}", username, password);
        Connection con = dbUtils.getConnection();

        try (PreparedStatement preStmt = con.prepareStatement("select * from referees where username=? and password=?")) {
            preStmt.setString(1, username);
            preStmt.setString(2, password);

            try (ResultSet result = preStmt.executeQuery()) {
                if (result.next()) {
                    Referee referee = new Referee(
                            result.getString("firstName"),
                            result.getString("lastName"),
                            result.getString("username"),
                            result.getString("password")
                    );
                    referee.setId(result.getInt("id"));
                    return logger.traceExit(referee);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit((Referee) null);
    }

    @Override public void add(Referee entity) {  }
    @Override public void delete(Integer id) { }
    @Override public void update(Referee entity, Integer id) {  }
    @Override public Referee findOne(Integer id) { return null; }
    @Override public Iterable<Referee> findAll() { return null; }
}