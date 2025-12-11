package org.example.services;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.example.annotations.ToLog;
import org.example.model.Comment;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
public class CommentService {

    private final Logger logger = Logger.getLogger(CommentService.class.getName());

    public String publishComment(Comment comment){
        logger.info("Your comment has been published" + comment.getText());
        return "SUCCESS PUBLISHING COMMENT";
    }

    @ToLog
    public String deleteComment(Comment comment){
        logger.info("Deleteing the comment: " + comment.getText());
        return "SUCCESS FOR DELETING COMMENT";
    }

    public String editComment(Comment comment){
        logger.info("Editing comment: " + comment.getText());
        return "SUCCESS FOR EDITING COMMENT";
    }


}
