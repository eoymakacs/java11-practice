package main.java.com.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.time.Duration;

/**
 JEP 321 standardizes the HTTP Client API in Java 11. 
 It supports HTTP/1.1, HTTP/2, synchronous and asynchronous requests, and replaces the older HttpURLConnection.
 
| Feature / Aspect                 | Old Way: `HttpURLConnection` (Java 8 & earlier)                                                | New Way: `HttpClient` (Java 11)                                                 |
| -------------------------------- | ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| **API location**                 | `java.net.HttpURLConnection`                                                                   | `java.net.http.HttpClient`                                                      |
| **HTTP Versions**                | HTTP/1.1 only                                                                                  | HTTP/1.1 and HTTP/2 (auto-negotiated)                                           |
| **Asynchronous support**         | None (manual threading needed)                                                                 | Built-in: `sendAsync()` returns `CompletableFuture<HttpResponse>`               |
| **Synchronous requests**         | `conn.getInputStream()` + manual reading                                                       | `client.send(request, BodyHandlers.ofString())`                                 |
| **Code verbosity**               | Verbose: need to open connection, set method, headers, read stream, handle exceptions manually | Concise builder pattern; headers, body, method configured in `HttpRequest`      |
| **Request body handling**        | Manual `OutputStream` writing                                                                  | `BodyPublishers.ofString()`, `ofByteArray()`, `ofFile()`                        |
| **Response handling**            | Read manually from `InputStream`                                                               | `BodyHandlers.ofString()`, `ofByteArray()`, `ofFile()` etc.                     |
| **Timeouts**                     | `conn.setConnectTimeout()`, `conn.setReadTimeout()`                                            | `HttpClient.newBuilder().connectTimeout(Duration)`                              |
| **Redirect handling**            | Manual or via `setInstanceFollowRedirects`                                                     | Built-in: `.followRedirects(HttpClient.Redirect.NORMAL)`                        |
| **Streaming / reactive support** | Not supported natively                                                                         | Supports async streaming via `sendAsync()` and `BodyHandler`                    |
| **Ease of use**                  | More boilerplate; error-prone                                                                  | Modern, fluent builder API; easier to read and maintain                         |
| **Dependencies**                 | Standard JDK, but often supplemented with Apache/OkHttp for features                           | Fully in JDK; no external libraries required for basic HTTP/2 and async support |

Key Takeaways:
    - HTTP/2 + async support is the biggest improvement.
    - The new API is cleaner and more maintainable—less boilerplate for GET/POST/PUT/DELETE requests.
    - Good for microservices and REST clients, especially in modern Spring Boot applications.
    - Reduces the need for external HTTP client libraries for standard requests.
 */
public class HttpClientDemo {

    public static void main(String[] args) throws Exception {
        // Create a HttpClient with default configuration
        HttpClient client = HttpClient.newBuilder()
                                      .version(HttpClient.Version.HTTP_2)  // Use HTTP/2 if supported
                                      .connectTimeout(Duration.ofSeconds(10))
                                      .build();

        // --- Example 1: Simple GET request ---
        HttpRequest getRequest = HttpRequest.newBuilder()
                                            .uri(new URI("https://jsonplaceholder.typicode.com/posts/1"))
                                            .GET()
                                            .build();

        HttpResponse<String> getResponse = client.send(getRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("--- GET Response ---");
        System.out.println("Status code: " + getResponse.statusCode());
        System.out.println("Body: " + getResponse.body());

        // --- Example 2: POST request with JSON payload ---
        String jsonPayload = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";

        HttpRequest postRequest = HttpRequest.newBuilder()
                                             .uri(new URI("https://jsonplaceholder.typicode.com/posts"))
                                             .header("Content-Type", "application/json")
                                             .POST(BodyPublishers.ofString(jsonPayload))
                                             .build();

        HttpResponse<String> postResponse = client.send(postRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n--- POST Response ---");
        System.out.println("Status code: " + postResponse.statusCode());
        System.out.println("Body: " + postResponse.body());
    }
}

