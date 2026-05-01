package triathlon.repository;

import triathlon.model.Referee;

public interface IRefereeRepository extends Repository<Integer, Referee> {

    Referee findByUsernameAndPassword(String username, String password);
}