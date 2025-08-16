package com.example.poolmaintenance.Controller;

import com.example.poolmaintenance.Api.ApiResponse;
import com.example.poolmaintenance.Model.Comment;
import com.example.poolmaintenance.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComment(){
        return ResponseEntity.status(200).body(commentService.getComment());
    }

    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addComment(@PathVariable Integer userId ,@Valid @RequestBody Comment comment){
       comment.setUserId(userId);
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment add succ"));
    }

    @GetMapping("/get/{companyId}")
    public ResponseEntity<?> getCommentByCompanyId(@PathVariable Integer companyId){
        return ResponseEntity.status(200).body(commentService.getCommentByCompanyId(companyId));
    }

    @GetMapping("/get/{companyId}/min/{rating}")
    public ResponseEntity<?> getByCompanyIdAndMinRating(@PathVariable Integer companyId, @PathVariable Integer rating){
        return ResponseEntity.status(200).body(commentService.getByCompanyIdAndMinRating(companyId, rating));
    }


}
