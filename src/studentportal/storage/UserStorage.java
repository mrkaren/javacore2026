package studentportal.storage;

import studentportal.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserStorage {

    private Map<String, User> userMap = new HashMap<>();

    public void add(User user) {
        userMap.put(user.getEmail(), user);
    }

    public User getByEmail(String email) {
        return userMap.get(email);
    }


}
