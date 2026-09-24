package repository;

import domain.Atm;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class AtmRepository {

    Map<String, Atm> repository = new ConcurrentHashMap<>();

    public Optional<Atm> findById(String atmId) {
        return Optional.ofNullable(repository.get(atmId));
    }

    public void save(Atm atm){
        repository.put(atm.getId(), atm);
    }

}
