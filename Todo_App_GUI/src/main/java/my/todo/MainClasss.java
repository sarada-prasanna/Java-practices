package my.todo;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class MainClasss {
	
	public static void getAllTodos() throws IOException, InterruptedException {
		HttpClient client = HttpClient.newHttpClient();
    	HttpRequest request = HttpRequest.newBuilder()
    		    .uri(URI.create("http://localhost:8080/todos"))
    		    .GET()
    		    .build();

    		HttpResponse<String> response;
    		response = client.send(request, HttpResponse.BodyHandlers.ofString());
    	    //System.out.println(response.body());
    	    
    	    ObjectMapper mapper = new ObjectMapper();
    	    List<Todo> todos = mapper.readValue(response.body(), new TypeReference<List<Todo>>() {});
    	    
    	    for(Todo todo : todos) {
    	    	System.out.println("Todo id           : "+todo.getId());
    	    	System.out.println("Todo Todo         : "+todo.getTodo());
    	    	System.out.println("Todo Description  : "+todo.getDescription());
    	    	System.out.println("Todo UpdateAt     : "+todo.getUpdateAt());
    	    	System.out.println("Todo Completed At : "+todo.getCompleted());
    	    	System.out.println("Todo Created At   : "+todo.getCreatedAt());
    	    	System.out.println("----------------------------------------");
    	    }
	}
	
	public static void addTodo() throws IOException, InterruptedException {
		Todo newTodo = new Todo();
		newTodo.setTodo("do homw work");
		newTodo.setDescription("Before 8 pm");
		newTodo.setCompleted(true);
		newTodo.setCreatedAt(new Date()); // optional
		newTodo.setUpdateAt(new Date()); // initially null

		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(newTodo);

		
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
			    .uri(URI.create("http://localhost:8080/todos"))
			    .POST(HttpRequest.BodyPublishers.ofString(json))
			    .header("Content-Type", "application/json")
			    .build();

	    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		System.out.println(response.body());
	}
	
	public static void updateTodo() throws IOException, InterruptedException {
		
		Todo todoToUpdate = new Todo();
		todoToUpdate.setId("6813b53426872e66482518f1"); // existing ID
		todoToUpdate.setTodo("buy chicken and fish");
		todoToUpdate.setDescription("chicken mutton and fish");
		todoToUpdate.setCompleted(true);
		todoToUpdate.setCreatedAt(new Date()); // preserve original
		todoToUpdate.setUpdateAt(new Date()); // set new update time
		
		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(todoToUpdate);

		
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
			    .uri(URI.create("http://localhost:8080/todos/"+todoToUpdate.getId()))
			    .PUT(HttpRequest.BodyPublishers.ofString(json))
			    .header("Content-Type", "application/json")
			    .build();

		HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		System.out.println("Update Response "+response.body());
	}
	
	public static void deleteTodo() throws IOException, InterruptedException {
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
			    .uri(URI.create("http://localhost:8080/todos/6813b4c126872e66482518f0"))
			    .DELETE()
			    .build();

	    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
		System.out.println("Deleted with status: " + response.statusCode());

	}
	
	public static void main(String[] args) throws IOException, InterruptedException {
		//getAllTodos();
		//deleteTodo();
		//updateTodo();
		//addTodo();
	}
}
