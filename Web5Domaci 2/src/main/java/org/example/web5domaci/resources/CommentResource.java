package org.example.web5domaci.resources;


import org.example.web5domaci.entites.Comment;
import org.example.web5domaci.services.CommentService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/comments")
public class CommentResource {

    @Inject
    private CommentService commentService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllComments() {
        return Response.ok(commentService.allComments()).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Comment createComment(@Valid Comment comment) {
        return commentService.addComment(comment);
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Comment getComment(@PathParam("id") Integer id) {
        return commentService.findComment(id);
    }

    @DELETE
    @Path("/{id}")
    public void deleteComment(@PathParam("id") Integer id) {
        commentService.deleteComment(id);
    }
}
