package com.nak.demo.controller;

import com.nak.demo.dto.base.Response;
import com.nak.demo.dto.external.JsonPlaceholderPostDto;
import com.nak.demo.service.JsonPlaceholderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/json-placeholder")
public class JsonPlaceholderController {
    @Autowired
    private JsonPlaceholderService testService;

    @GetMapping("/posts")
    public ResponseEntity<Object> getPosts(){

        List<JsonPlaceholderPostDto> res = testService.getPosts();

        return ResponseEntity.status(HttpStatus.OK)
                .body(Response.success("200","success","success",res));
    }
    @GetMapping("/comments")
    public ResponseEntity<Object> getComments(){
        List<JsonPlaceholderPostDto> res = testService.getComments();

        return ResponseEntity.status(HttpStatus.OK)
                .body(Response.success("200","success","success",res));
    }

}
