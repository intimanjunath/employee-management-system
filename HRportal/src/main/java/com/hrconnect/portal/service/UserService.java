package com.hrconnect.portal.service;

import com.hrconnect.portal.model.User;

public interface UserService {
    User validateUser(String email, String password);
}
