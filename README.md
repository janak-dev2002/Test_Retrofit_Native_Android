# Retrofit Learning Project - Complete Guide

This Android application is designed as a comprehensive learning resource for Retrofit, covering all major features and best practices. It uses the JSONPlaceholder API (https://jsonplaceholder.typicode.com/) for demonstration.

## 🚀 Features Covered

### 1. **HTTP Methods**
- **GET**: Retrieve data (all posts, single post, users)
- **POST**: Create new resources
- **PUT**: Full resource updates
- **PATCH**: Partial resource updates
- **DELETE**: Remove resources

### 2. **Retrofit Annotations**
- `@GET`, `@POST`, `@PUT`, `@PATCH`, `@DELETE` - HTTP method annotations
- `@Path` - URL path parameters
- `@Query` - URL query parameters
- `@QueryMap` - Dynamic query parameters
- `@Body` - Request body (JSON)
- `@Field` - Form field data
- `@FieldMap` - Dynamic form data
- `@FormUrlEncoded` - Form-encoded requests

### 3. **Advanced Features**
- **Gson Converter** - Automatic JSON parsing
- **HTTP Logging Interceptor** - Request/response logging
- **OkHttpClient** - Custom HTTP client configuration
- **Singleton Pattern** - Efficient Retrofit instance management
- **Error Handling** - Proper response and network error handling

## 📱 App Structure

### Models (`model` package)
- **Post.java** - Blog post model with GSON annotations
- **User.java** - User model with nested objects (Address, Company, Geo)
- **Comment.java** - Comment model for posts

### API Interface (`api` package)
- **JsonPlaceholderApi.java** - Complete API interface demonstrating all HTTP methods and annotations

### Network (`network` package)
- **RetrofitClient.java** - Singleton Retrofit client with proper configuration

### UI (`adapter` package)
- **PostAdapter.java** - RecyclerView adapter with ViewHolder pattern
- **MainActivity.java** - Main activity with all API demonstrations

## 🔧 Key Learning Points

### 1. **Retrofit Setup**
```java
// Build Retrofit instance
Retrofit retrofit = new Retrofit.Builder()
    .baseUrl("https://jsonplaceholder.typicode.com/")
    .client(okHttpClient)
    .addConverterFactory(GsonConverterFactory.create())
    .build();
```

### 2. **API Interface Definition**
```java
@GET("posts")
Call<List<Post>> getAllPosts();

@GET("posts/{id}")
Call<Post> getPostById(@Path("id") int postId);

@POST("posts")
Call<Post> createPost(@Body Post post);
```

### 3. **Making API Calls**
```java
Call<List<Post>> call = apiService.getAllPosts();
call.enqueue(new Callback<List<Post>>() {
    @Override
    public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
        if (response.isSuccessful()) {
            // Handle success
        }
    }
    
    @Override
    public void onFailure(Call<List<Post>> call, Throwable t) {
        // Handle failure
    }
});
```

### 4. **Model Classes with GSON**
```java
public class Post {
    @SerializedName("userId")
    private int userId;
    
    @SerializedName("id")
    private int id;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("body")
    private String body;
    
    // Getters and setters...
}
```

## 📖 How to Use This Learning Project

### 1. **Start with GET Requests**
- Tap "GET All Posts" to see basic GET request
- Tap "GET Post by ID" to see path parameters
- Observe the logging in Android Studio's Logcat

### 2. **Try POST Requests**
- Tap "POST Create" to see how to send data
- Notice how the response shows the created post

### 3. **Experiment with Updates**
- Tap "PUT Update" for full resource updates
- Tap "PATCH Update" for partial updates
- Compare the differences between PUT and PATCH

### 4. **Test DELETE Operations**
- Tap "DELETE Post" to see resource deletion
- Note that JSONPlaceholder simulates deletion

### 5. **Explore Different Data Types**
- Tap "GET Users" to see complex nested objects
- Check logs to see how GSON handles nested JSON

## 🛠️ Dependencies Used

```gradle
// Retrofit core
implementation("com.squareup.retrofit2:retrofit:2.9.0")

// GSON converter for JSON parsing
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// HTTP logging interceptor for debugging
implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

// RecyclerView for displaying lists
implementation("androidx.recyclerview:recyclerview:1.3.2")
implementation("androidx.cardview:cardview:1.0.0")
```

## 🔍 Understanding the Code

### RetrofitClient.java
- **Singleton Pattern**: Ensures one Retrofit instance
- **HTTP Logging**: Logs all requests and responses
- **Base URL Configuration**: Centralized API endpoint
- **Converter Factory**: Handles JSON serialization/deserialization

### JsonPlaceholderApi.java
- **Complete API Coverage**: All HTTP methods demonstrated
- **Annotation Examples**: Every major Retrofit annotation shown
- **Parameter Types**: Path, Query, Body, Field, and Map parameters

### MainActivity.java
- **Comprehensive Examples**: Each HTTP method properly implemented
- **Error Handling**: Network and HTTP error management
- **UI Integration**: RecyclerView with adapter pattern
- **Logging**: Detailed logging for learning purposes

## 📚 Learning Progression

1. **Beginner**: Start with GET requests and understand basic concepts
2. **Intermediate**: Explore POST, PUT, PATCH operations
3. **Advanced**: Study error handling, interceptors, and custom configurations

## 🌐 API Endpoints Used

- `GET /posts` - Get all posts
- `GET /posts/{id}` - Get specific post
- `GET /users` - Get all users
- `GET /comments` - Get comments
- `POST /posts` - Create new post
- `PUT /posts/{id}` - Update entire post
- `PATCH /posts/{id}` - Partial update
- `DELETE /posts/{id}` - Delete post

## 🎯 Best Practices Demonstrated

1. **Singleton Pattern** for Retrofit client
2. **Proper error handling** with try-catch and callbacks
3. **Logging** for debugging and learning
4. **Model classes** with GSON annotations
5. **UI separation** with adapters and ViewHolders
6. **Memory management** with efficient RecyclerView usage

## 🔧 Customization Tips

- Modify `BASE_URL` in RetrofitClient to use different APIs
- Add authentication headers using interceptors
- Implement timeout configurations
- Add custom converters for different data formats
- Extend error handling for specific use cases

## 📝 Notes for Learners

- **Check Logcat** for detailed request/response information
- **Experiment** with different parameters and data
- **Study the code** structure and patterns used
- **Try modifications** to understand behavior changes
- **Use breakpoints** to debug and understand flow

This project serves as a complete reference for Retrofit implementation in Android development. Each feature is documented and demonstrated with practical examples.
