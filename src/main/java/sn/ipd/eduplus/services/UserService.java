package sn.ipd.eduplus.services;

import sn.ipd.eduplus.dtos.RegisterRequest;
import sn.ipd.eduplus.entities.User;

public interface UserService {
    User registerUser(RegisterRequest registerRequest);
}