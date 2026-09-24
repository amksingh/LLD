package service;

import domain.Atm;
import domain.state.IdleState;
import domain.state.OutOfServiceState;
import repository.AtmRepository;

public class AtmService {

    private AtmRepository atmRepository;

    public AtmService(AtmRepository atmRepository) {
        this.atmRepository = atmRepository;
    }

    public void bringOnline(String atmId) {
        Atm atm = atmRepository.findById(atmId)
                .orElseThrow(() -> new IllegalArgumentException("invalid atm id"));
        atm.setCurrentState(new IdleState());
        atmRepository.save(atm);
    }

    public void takeOffline(String atmId) {
        Atm atm = atmRepository.findById(atmId)
                .orElseThrow(() -> new IllegalArgumentException("invalid atm id"));
        atm.setCurrentState(new OutOfServiceState());
        atmRepository.save(atm);
    }

    public int auditCash(String atmId) {
        Atm atm = atmRepository.findById(atmId)
                .orElseThrow(() -> new IllegalArgumentException("invalid atm id"));
        return atm.getCashDrawer().auditCash();
    }

    public Atm getAtm(String atmId){
        return atmRepository.findById(atmId).orElse(null);
    }
}
