package domain;

import java.util.UUID;

public class Subscriber {
    private String id;
    private String name;
    private  boolean isOnline;
    private String email;
    private long createdAt;
    private long lasthearBeat;
    private String realTimeConnectionId;

    public Subscriber(String name, boolean isOnline, String email, String realTimeConnectionId) {
        this.name = name;
        this.isOnline = isOnline;
        this.email = email;
        this.realTimeConnectionId = realTimeConnectionId;
        this.id = UUID.randomUUID().toString();
        this.createdAt = System.currentTimeMillis();
    }

    public String getRealTimeConnectionId() {
        return realTimeConnectionId;
    }

    public long getLasthearBeat() {
        return lasthearBeat;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getEmail() {
        return email;
    }

    public boolean isOnline() {
        return isOnline;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public void setRealTimeConnectionId(String realTimeConnectionId) {
        this.realTimeConnectionId = realTimeConnectionId;
    }

    public void setLasthearBeat(long lasthearBeat) {
        this.lasthearBeat = lasthearBeat;
    }

    public void setOnline(boolean online) {
        isOnline = online;
    }
}
