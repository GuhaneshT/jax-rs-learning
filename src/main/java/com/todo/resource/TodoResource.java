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
    
    //basic crud operations
    @GET
    public List<Todo> getTodos() {
        return todos;
    }

    @POST
    public Response addTodo(Todo todo) {
        todos.add(todo);
        return Response.status(Response.Status.CREATED).entity(todo).build();
    }

    @PUT
    @Path("/update_status/{id}")
    public Response updateStatus(@PathParam("id") int id, @QueryParam("completed") boolean completed) {
        for (Todo todo : todos) {
            if (todo.getId() == id) {                
                todo.setCompleted(completed);
                return Response.ok(todo).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("/update_title/{id}")
    public Response updateTitle(@PathParam("id") int id,@QueryParam("title") String title){
        for (Todo todo : todos) {
            if (todo.getId() == id) {                
                todo.setTitle(title);
                return Response.ok(todo).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
    
    @PUT
    @Path("/update_priority/{id}")
    public Response updatePriority(@PathParam("id") int id,@QueryParam("priority") int priority){
        for (Todo todo : todos) {
            if (todo.getId() == id) {                
                todo.setPriority(priority);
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

    //advanced display operations
    @GET
    @Path("/completed")
    public List<Todo> getCompletedTodos() {
        List<Todo> completedTodos = new ArrayList<>();
        for (Todo todo : todos) {
            if (todo.isCompleted()) {
                completedTodos.add(todo);
            }
        }
        return completedTodos;
    }

    @GET
    @Path("/pending")
    public List<Todo> getPendingTodos() {   
        List<Todo> pendingTodos = new ArrayList<>();
        for (Todo todo : todos) {
            if (!todo.isCompleted()) {
                pendingTodos.add(todo);
            }
        }
        return pendingTodos;
    }
    @GET
    @Path("/high_priority")
    public List<Todo> getHighPriorityTodos() {
        List<Todo> highPriorityTodos = new ArrayList<>();
        for (Todo todo : todos) {
            if (todo.getPriority() >= 7) {
                highPriorityTodos.add(todo);
            }
        }
        return highPriorityTodos;
    }
    
    @GET
    @Path("/sort_priority")
    public List<Todo> getSortedTodos() {
        todos.sort((todo1, todo2) -> Integer.compare(todo2.getPriority(), todo1.getPriority()));
        return todos;
    }
}
