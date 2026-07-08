package org.example.web5domaci;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

import org.example.web5domaci.repositories.CommentRepository;
import org.example.web5domaci.repositories.InMemoryCommentRepository;
import org.example.web5domaci.repositories.InMemoryPostRepository;
import org.example.web5domaci.repositories.PostRepository;
import org.example.web5domaci.services.CommentService;
import org.example.web5domaci.services.PostService;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.ServerProperties;

import javax.inject.Singleton;
import javax.ws.rs.ApplicationPath;

@ApplicationPath("/api")
public class HelloApplication extends ResourceConfig {

    public HelloApplication() {
        property(ServerProperties.BV_SEND_ERROR_IN_RESPONSE, true);

        AbstractBinder binder = new AbstractBinder() {
            @Override
            protected void configure() {
                bind(InMemoryPostRepository.class).to(PostRepository.class).in(Singleton.class);
                bind(InMemoryCommentRepository.class).to(CommentRepository.class).in(Singleton.class);
                bindAsContract(PostService.class).in(Singleton.class);
                bindAsContract(CommentService.class).in(Singleton.class);
            }
        };
        register(binder);
        packages("org/example/web5domaci/resources");
    }
}
