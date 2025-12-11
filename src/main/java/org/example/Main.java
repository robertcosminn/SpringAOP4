package org.example;

import org.example.config.ProjectConfiguration;
import org.example.model.Comment;
import org.example.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.logging.Logger;

public class Main {

    private static Logger logger = Logger.getLogger(Main.class.getName());


    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        Comment comment = new Comment();
        comment.setAuthor("Tom Hardy");
        comment.setText("Thomas Riordan");

        var service = context.getBean(CommentService.class);

        service.publishComment(comment);

        service.deleteComment(comment);

        logger.info("FINAL");

    }
}