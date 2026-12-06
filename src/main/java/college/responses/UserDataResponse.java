package college.responses;

import com.college.User;
import com.college.responses.BasicResponse;

public class UserDataResponse extends BasicResponse {
    private User user;

    public UserDataResponse(User user) {
        this.user = user;
    }

    public UserDataResponse(boolean success, Integer errorCode, User user) {
        super(success, errorCode);
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
