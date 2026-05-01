package triathlon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import triathlon.model.Race;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class RaceDbRepository implements IRaceRepository {

    private DbUtils dbUtils;
    private static final Logger logger = LogManager.getLogger();

    public RaceDbRepository(Properties props) {
        logger.info("Initializing RaceDbRepository with properties: {}", props);
        dbUtils = new DbUtils(props);
    }

    @Override
    public void add(Race entity) {
        logger.traceEntry("entering add with entity {}", entity);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("insert into races (name) values (?)")) {
            preStmt.setString(1, entity.getName());
            int result = preStmt.executeUpdate();
            logger.info("Saved {} instances", result);
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        logger.traceExit();
    }

    @Override
    public void delete(Integer id) {
        logger.traceEntry("entering delete with id {}", id);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("delete from races where id=?")) {
            preStmt.setInt(1, id);
            int result = preStmt.executeUpdate();
            logger.info("Deleted {} instances", result);
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        logger.traceExit();
    }

    @Override
    public void update(Race entity, Integer id) {
        logger.traceEntry("entering update with id {} and entity {}", id, entity);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("update races set name=? where id=?")) {
            preStmt.setString(1, entity.getName());
            preStmt.setInt(2, id);
            int result = preStmt.executeUpdate();
            logger.info("Updated {} instances", result);
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        logger.traceExit();
    }

    @Override
    public Race findOne(Integer id) {
        logger.traceEntry("entering findOne with id {}", id);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("select * from races where id=?")) {
            preStmt.setInt(1, id);
            try (ResultSet result = preStmt.executeQuery()) {
                if (result.next()) {
                    Race race = new Race(result.getString("name"));
                    race.setId(result.getInt("id"));
                    return logger.traceExit(race);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit((Race) null);
    }

    @Override
    public Iterable<Race> findAll() {
        logger.traceEntry();
        List<Race> races = new ArrayList<>();
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("select * from races")) {
            try (ResultSet result = preStmt.executeQuery()) {
                while (result.next()) {
                    int id = result.getInt("id");
                    String name = result.getString("name");
                    Race race = new Race(name);
                    race.setId(id);
                    races.add(race);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit(races);
    }
}