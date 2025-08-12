package com.cloe.courier.service;

import com.cloe.courier.model.BaseResponse;
import org.springframework.stereotype.Service;

@Service
public interface MailService extends Service {
    BaseResponse sendPassword(String email, String username, String password, boolean isUpdate);
}
