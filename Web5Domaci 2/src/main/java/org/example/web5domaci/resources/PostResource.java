package org.example.web5domaci.resources;


import org.example.web5domaci.entites.Comment;
import org.example.web5domaci.entites.Post;
import org.example.web5domaci.services.PostService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/posts")
public class PostResource {

    @Inject
    private PostService postService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPosts() {
        return Response.ok(postService.allPosts()).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Post createPost(@Valid Post post) {
        return postService.addPost(post);
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Post getPost(@PathParam("id") Integer id) {
        return postService.findPost(id);
    }

    @DELETE
    @Path("/{id}")
    public void deletePost(@PathParam("id") Integer id) {
        postService.deletePost(id);
    }

    @POST
    @Path("/{postId}/comments")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addCommentToPost(@PathParam("postId") Integer postId, Comment comment) {
        Comment addedComment = postService.addCommentToPost(postId, comment);
        if (addedComment != null) {
            return Response.status(Response.Status.CREATED).entity(addedComment).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).entity("Post not found").build();
        }
    }




}
