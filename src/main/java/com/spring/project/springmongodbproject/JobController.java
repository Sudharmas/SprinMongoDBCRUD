package com.spring.project.springmongodbproject;


import com.spring.project.springmongodbproject.model.Post;
import com.spring.project.springmongodbproject.repository.PostRepo;
import com.spring.project.springmongodbproject.repository.Search;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
public class JobController {


    @Autowired
    PostRepo repo;

    @Autowired
    Search searchRepo;


    @Hidden
    @RequestMapping(value="/")
    public void redirect( HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui.html");
    }


    @PostMapping("/addpost")
    public Post addpost(@RequestBody Post post) {
        return repo.save(post);
    }

    @GetMapping("/getjobs")
    public List<Post> getJobs() {
        return repo.findAll();
    }

    @GetMapping("/search/{text}")
    public List<Post> search(@PathVariable String text){
        return searchRepo.searchByText(text);
    }

    @PutMapping("/updatepost/{text}")
    public ResponseEntity<Post> updatePost(@PathVariable String text, @RequestBody Post updatedPost) {
        Optional<Post> existingPostOptional = repo.findById(text);

        if (existingPostOptional.isPresent()) {
            Post existingPost = existingPostOptional.get();

            existingPost.setProfile(updatedPost.getProfile());
            existingPost.setDesc(updatedPost.getDesc());
            existingPost.setExp(updatedPost.getExp());
            existingPost.setTech(updatedPost.getTech());

            return ResponseEntity.ok(repo.save(existingPost));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deletepost/{id}")
    public ResponseEntity<String> deletePost(@PathVariable String id) {

        Optional<Post> existingPostOptional = repo.findById(id);

        if (existingPostOptional.isPresent()) {
            repo.deleteById(id);
            return ResponseEntity.ok("Post with ID " + id + " deleted successfully.");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}