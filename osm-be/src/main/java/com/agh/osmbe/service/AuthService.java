package com.agh.osmbe.service;

import com.agh.osmbe.UserRepository;
import com.agh.osmbe.dto.RequestUserDto;
import com.agh.osmbe.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthService {

    final UserRepository userRepository;

    @Transactional
    public void signup(RequestUserDto requestUserDto) {

        //TODO : 전역 에러처리? 커스텀 예외 처리 ?
        if (userRepository.existsByEmail(requestUserDto.getEmail())) {
            throw new IllegalStateException("email already exists");
        }

        //TODO : Bcrypt 암호화 필요
        User user = User.builder()
                .email(requestUserDto.getEmail())
                .password(requestUserDto.getPassword())
                .name(requestUserDto.getName())
                .build();

        userRepository.save(user);
    }
}
