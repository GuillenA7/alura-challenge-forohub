package com.alura.forohub.service;

import com.alura.forohub.dto.RespRequestDTO;
import com.alura.forohub.dto.RespResponseDTO;
import com.alura.forohub.model.Response;
import com.alura.forohub.repository.ResponseRepository;
import com.alura.forohub.repository.TopicRepository;
import com.alura.forohub.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ResponseService {

    private final ResponseRepository responseRepository;
    private final TopicRepository topicRepository;
    private final UserRepository userRepository;

    public ResponseService(ResponseRepository responseRepository, TopicRepository topicRepository, UserRepository userRepository) {
        this.responseRepository = responseRepository;
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
    }

    public RespResponseDTO register(RespRequestDTO data) {
        var topic = topicRepository.getReferenceById(data.topicId());
        var user = userRepository.getReferenceById(data.userId());

        var response = new Response();
        response.setMessage(data.message());
        response.setCreationDate(LocalDateTime.now());
        response.setUser(user);
        response.setTopic(topic);
        responseRepository.save(response);
        return new RespResponseDTO(response);
    }
}
