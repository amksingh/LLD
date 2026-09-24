package repository;

import domain.Session;

import javax.swing.text.html.Option;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class SessionRepository {

    Map<String, Session> repository = new ConcurrentHashMap<>();

    public Optional getSession(String sessionId){
        return Optional.ofNullable(repository.get(sessionId));
    }

    public void save(Session session) {
        repository.put(session.getSessionId(), session);
    }
}
