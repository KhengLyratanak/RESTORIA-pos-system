package com.nak.demo.service;

import com.nak.demo.common.config.ApplicationConfiguration;
import com.nak.demo.common.wrapper.WebClientWrapper;
import com.nak.demo.dto.external.JsonPlaceholderPostDto;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class JsonPlaceholderService {
    @Autowired
    private WebClientWrapper webClientWrapper;

    @Autowired
    private ApplicationConfiguration appConfig;

    private String BASE_URL;
    private String POST_URI;
    private String COMMENT_URI;
    @PostConstruct
    private void init() {
        this.BASE_URL = appConfig.getJsonPlaceholder().getBaseUrl();
        this.POST_URI = appConfig.getJsonPlaceholder().getPostsUri();
        this.COMMENT_URI = appConfig.getJsonPlaceholder().getCommentsUri();

    }

    public List<JsonPlaceholderPostDto> getPosts(){
        String url = BASE_URL.concat(POST_URI);

        List<JsonPlaceholderPostDto> response = (List<JsonPlaceholderPostDto>) webClientWrapper.getSync(url,
                List.class);

        return response;
    }
    public List<JsonPlaceholderPostDto> getComments() {
        String url = BASE_URL.concat(COMMENT_URI);

         List<JsonPlaceholderPostDto> response = (List<JsonPlaceholderPostDto>) webClientWrapper.getSync(url,List.class);

        return response;
    }

}