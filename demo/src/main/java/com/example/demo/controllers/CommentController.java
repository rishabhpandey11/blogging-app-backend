package com.example.demo.controllers;

import com.example.demo.payloads.ApiResponse;
import com.example.demo.payloads.CommentDto;
import com.example.demo.services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/post/{postId}/comments")
    public ResponseEntity<CommentDto> createComment(
            @RequestBody CommentDto commentDto,
            @PathVariable Integer postId
    ){
  CommentDto createComment = this.commentService.createComment(commentDto , postId );

  return new ResponseEntity<CommentDto>(createComment , HttpStatus.CREATED);

    }


    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<ApiResponse> deleteComments(

            @PathVariable Integer commentId
    ){
       this.commentService.deleteComment( commentId );

        return new ResponseEntity<ApiResponse>(new ApiResponse("Comment deleted successfully", true) , HttpStatus.OK);

    }
}
