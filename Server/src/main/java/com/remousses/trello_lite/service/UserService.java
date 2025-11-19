package com.remousses.trello_lite.service;

import com.remousses.trello_lite.component.ModelMapperCustomize;
import com.remousses.trello_lite.model.dto.UserDto;
import com.remousses.trello_lite.model.entity.User;
import com.remousses.trello_lite.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ModelMapperCustomize modelMapper;

    public Set<UserDto> getAll() {
        return modelMapper.map(new HashSet<>(userRepository.findAll()), UserDto.class);
    }

    public Optional<UserDto> getById(Long id) {
        return userRepository.findById(id).map(user -> modelMapper.map(user, UserDto.class));
    }

    public UserDto save(User user) {
        return modelMapper.map(userRepository.save(user), UserDto.class);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}