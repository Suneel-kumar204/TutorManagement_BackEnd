
package com.tutor.service;

import com.tutor.model.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String loginId, String password);

    void resetPassword(String phonenumber, String newPassword);

}
