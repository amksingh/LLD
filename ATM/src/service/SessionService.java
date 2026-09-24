package service;

import domain.Session;
import domain.exception.InvalidAtmOperationException;
import repository.SessionRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public class SessionService {

    private  SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public  Session getSession(String sessionId) {
        return (Session) sessionRepository.getSession(sessionId).orElse(null);
    }

    public Session startSession(String id, String cardId) {
        Session session = new Session(UUID.randomUUID().toString(),id,cardId, LocalDateTime.now(),
                LocalDateTime.now().plusMinutes(5));
        sessionRepository.save(session);
        return session;
    }

    public void endSession(String sessionId) {
        Session session = getSession(sessionId);
        if(session == null){
            System.out.println("no session is present");
            throw new InvalidAtmOperationException("no active session found");
        }
        session.setEndTime(LocalDateTime.now());
        sessionRepository.save(session);
    }

    public void save(Session session) {
        sessionRepository.save(session);
    }
}
