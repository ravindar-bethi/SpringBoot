package com.student.action.service;

import com.student.action.dao.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public final String EXTERNAL_STRING_URL = "https://jsonplaceholder.typicode.com/users";

    public List<Object> getExternalStudent(){
      Object[] students = restTemplate.getForObject(EXTERNAL_STRING_URL, Object[].class);
        System.out.println("Object[]:"+students[0]);
      return Arrays.asList(students);
    }

    public Mono<List> getEXTERNAL_STRING_URL_WebClient() {
        return webClientBuilder.build().get().uri(EXTERNAL_STRING_URL).retrieve().bodyToMono(List.class);
    }
}
