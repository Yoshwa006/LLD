package uber;

import java.util.HashSet;
import java.util.Set;

public class Data {

    private static Set<User> searchingUser = new HashSet<>();

    public static Set<User> getSearchingUser() {
        return searchingUser;
    }

    public static void setSearchingUser(Set<User> searchingUser) {
        Data.searchingUser = searchingUser;
    }

    public static void addUser(User user){
        searchingUser.add(user);
    }
}
