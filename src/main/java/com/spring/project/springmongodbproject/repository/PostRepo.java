package com.spring.project.springmongodbproject.repository;

import com.spring.project.springmongodbproject.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PostRepo extends MongoRepository<Post, String> {



    List<Post> findPostByProfile(String profile);

    void deletePostByProfile(String text);
}
