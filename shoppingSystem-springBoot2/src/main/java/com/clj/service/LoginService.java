package com.clj.service;

import com.clj.domain.dto.LoginDto;
import com.clj.utils.Result;

import javax.servlet.http.HttpServletRequest;

public interface LoginService {
    Result login(LoginDto loginDto);

    Result loginOut(HttpServletRequest request);

}
