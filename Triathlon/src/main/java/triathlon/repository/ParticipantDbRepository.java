package triathlon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import triathlon.model.Participant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ParticipantDbRepository implements IParticipantRepository {

    private DbUtils dbUtils;
    private static final Logger logger = LogManager.getLogger();

    public ParticipantDbRepository(Properties props) {
        logger.info("Initializing ParticipantDbRepository with properties: {}", props);
        dbUtils = new DbUtils(props);
    }

    @Override
    public void add(Participant entity) {
        logger.traceEntry("entering add with entity {}", entity);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("insert into participants (name) values (?)")) {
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
        try (PreparedStatement preStmt = con.prepareStatement("delete from participants where id=?")) {
            preStmt.setInt(1, id);
            int result = preStmt.executeUpdate();
            logger.info("Deleted {} instances", result);
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        logger.traceExit();
    }

    @Override
    public void update(Participant entity, Integer id) {
        logger.traceEntry("entering update with id {} and entity {}", id, entity);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("update participants set name=? where id=?")) {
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
    public Participant findOne(Integer id) {
        logger.traceEntry("entering findOne with id {}", id);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("select * from participants where id=?")) {
            preStmt.setInt(1, id);
            try (ResultSet result = preStmt.executeQuery()) {
                if (result.next()) {
                    Participant p = new Participant(result.getString("name"));
                    p.setId(result.getInt("id"));
                    return logger.traceExit(p);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit((Participant) null);
    }

    @Override
    public Iterable<Participant> findAll() {
        logger.traceEntry();
        List<Participant> participants = new ArrayList<>();
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("select * from participants")) {
            try (ResultSet result = preStmt.executeQuery()) {
                while (result.next()) {
                    int id = result.getInt("id");
                    String name = result.getString("name");
                    Participant p = new Participant(name);
                    p.setId(id);
                    participants.add(p);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit(participants);
    }
}