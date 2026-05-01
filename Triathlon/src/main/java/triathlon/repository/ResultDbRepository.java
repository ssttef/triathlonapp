package triathlon.repository;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import triathlon.model.Result;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ResultDbRepository implements IResultRepository {

    private DbUtils dbUtils;
    private static final Logger logger = LogManager.getLogger();

    public ResultDbRepository(Properties props) {
        logger.info("Initializing ResultDbRepository with properties: {}", props);
        dbUtils = new DbUtils(props);
    }

    @Override
    public void add(Result entity) {
        logger.traceEntry("entering add with entity {}", entity);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement(
                "insert into results (participantId, raceId, points) values (?, ?, ?)")) {
            preStmt.setInt(1, entity.getParticipantId());
            preStmt.setInt(2, entity.getRaceId());
            preStmt.setDouble(3, entity.getPoints());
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
        try (PreparedStatement preStmt = con.prepareStatement("delete from results where id=?")) {
            preStmt.setInt(1, id);
            preStmt.executeUpdate();
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        logger.traceExit();
    }

    @Override
    public void update(Result entity, Integer id) {
        logger.traceEntry("entering update with id {} and entity {}", id, entity);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement(
                "update results set participantId=?, raceId=?, points=? where id=?")) {
            preStmt.setInt(1, entity.getParticipantId());
            preStmt.setInt(2, entity.getRaceId());
            preStmt.setDouble(3, entity.getPoints());
            preStmt.setInt(4, id);
            preStmt.executeUpdate();
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        logger.traceExit();
    }

    @Override
    public Result findOne(Integer id) {
        logger.traceEntry("entering findOne with id {}", id);
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("select * from results where id=?")) {
            preStmt.setInt(1, id);
            try (ResultSet result = preStmt.executeQuery()) {
                if (result.next()) {
                    Result res = new Result(
                            result.getInt("participantId"),
                            result.getInt("raceId"),
                            result.getDouble("points")
                    );
                    res.setId(result.getInt("id"));
                    return logger.traceExit(res);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit((Result) null);
    }

    @Override
    public Iterable<Result> findAll() {
        logger.traceEntry();
        List<Result> results = new ArrayList<>();
        Connection con = dbUtils.getConnection();
        try (PreparedStatement preStmt = con.prepareStatement("select * from results")) {
            try (ResultSet result = preStmt.executeQuery()) {
                while (result.next()) {
                    Result res = new Result(
                            result.getInt("participantId"),
                            result.getInt("raceId"),
                            result.getDouble("points")
                    );
                    res.setId(result.getInt("id"));
                    results.add(res);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit(results);
    }
    @Override
    public Iterable<Result> findByRace(Integer raceId) {
        logger.traceEntry("finding results for race {}", raceId);
        Connection con = dbUtils.getConnection();
        List<Result> results = new ArrayList<>();

        try (PreparedStatement preStmt = con.prepareStatement("select * from results where raceId=?")) {
            preStmt.setInt(1, raceId);
            try (ResultSet result = preStmt.executeQuery()) {
                while (result.next()) {
                    Result res = new Result(
                            result.getInt("participantId"),
                            result.getInt("raceId"),
                            result.getDouble("points")
                    );
                    res.setId(result.getInt("id"));
                    results.add(res);
                }
            }
        } catch (SQLException e) {
            logger.error("DB error {}", e);
        }
        return logger.traceExit(results);
    }
}