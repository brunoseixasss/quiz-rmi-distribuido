package quiz.common;

import java.io.Serializable;

public class PlayerInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final String avatar;

    public PlayerInfo(String id, String name, String avatar) {
        this.id = id;
        this.name = name;
        this.avatar = avatar;
    }

    public String getId()     { return id; }
    public String getName()   { return name; }
    public String getAvatar() { return avatar; }

    @Override
    public String toString() { return avatar + " " + name; }
}