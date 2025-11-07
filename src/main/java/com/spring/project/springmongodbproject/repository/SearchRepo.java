package com.spring.project.springmongodbproject.repository;

import com.spring.project.springmongodbproject.model.Post;

import java.util.ArrayList;
import java.util.List;

public interface SearchRepo{

    List<Post> searchByText(String text);

}
