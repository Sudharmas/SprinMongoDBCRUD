package com.spring.project.springmongodbproject.repository;

import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.spring.project.springmongodbproject.model.Post;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Component
public class Search implements SearchRepo {

    @Autowired
    MongoClient client;

    @Autowired
    MongoConverter mongoConverter;


    @Override
    public List<Post> searchByText(String text) {


        final List<Post> posts = new ArrayList<>();

        MongoDatabase database = client.getDatabase("JobPost");
        MongoCollection<Document> collection = database.getCollection("jobs");
        AggregateIterable<Document> result = collection
                .aggregate(Arrays.asList(new Document("$search", new Document("index", "default")
                        .append("text", new Document("query",text)
                                .append("path", Arrays.asList("tech", "desc", "profile")))), new Document("$sort", new Document("exp", -1L))));

        result.forEach(doc -> posts.add(mongoConverter.read(Post.class, doc)));

        return posts;
    }


}