package com.todo.resource;

import com.todo.model.Todo;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/todos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TodoResource {

    private static List<Todo> todos = new ArrayList<>();
    private static int idCounter = 1;

    @GET
    public List<Todo> getTodos() {
        return todos;
    }

    @POST
    public Response addTodo(Todo todo) {
        todo.setId(idCounter++);
        todos.add(todo);
        return Response.status(Response.Status.CREATED).entity(todo).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateTodo(@PathParam("id") int id, Todo updatedTodo) {
        for (Todo todo : todos) {
            if (todo.getId() == id) {
                todo.setTitle(updatedTodo.getTitle());
                todo.setCompleted(updatedTodo.isCompleted());
                return Response.ok(todo).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteTodo(@PathParam("id") int id) {
        todos.removeIf(todo -> todo.getId() == id);
        return Response.noContent().build();
    }
}
