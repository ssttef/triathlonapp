package triathlon.repository;

import triathlon.model.Result;

public interface IResultRepository extends Repository<Integer, Result> {

    Iterable<Result> findByRace(Integer raceId);
}