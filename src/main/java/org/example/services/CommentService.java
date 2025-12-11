package org.example.services;

import org.example.model.Comment;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class CommentService {

    Logger logger = Logger.getLogger(CommentService.class.getName());

    public String publishComment(Comment comment){

        logger.info("Your comment has been published" + comment.getText());
        return "SUCCESS";

    }


}
