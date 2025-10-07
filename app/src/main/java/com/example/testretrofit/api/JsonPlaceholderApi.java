package com.example.testretrofit.api;

import com.example.testretrofit.model.Comment;
import com.example.testretrofit.model.Post;
import com.example.testretrofit.model.User;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/**
 * Retrofit API interface demonstrating various HTTP methods and annotations
 * This interface covers all major Retrofit features for learning purposes
 */
public interface JsonPlaceholderApi {

    // ========== GET REQUESTS ==========

    /**
     * Get all posts - Simple GET request
     */
    @GET("posts")
    Call<List<Post>> getAllPosts();

    /**
     * Get post by ID - Path parameter example
     */
    @GET("posts/{id}")
    Call<Post> getPostById(@Path("id") int postId);

    /**
     * Get posts by user ID - Query parameter example
     */
    @GET("posts")
    Call<List<Post>> getPostsByUserId(@Query("userId") int userId);

    /**
     * Get posts with multiple query parameters
     */
    @GET("posts")
    Call<List<Post>> getPostsWithQueries(@Query("userId") int userId,
                                       @Query("_limit") int limit);

    /**
     * Get posts using QueryMap for dynamic parameters
     */
    @GET("posts")
    Call<List<Post>> getPostsWithQueryMap(@QueryMap Map<String, String> options);

    /**
     * Get all users
     */
    @GET("users")
    Call<List<User>> getAllUsers();

    /**
     * Get user by ID
     */
    @GET("users/{id}")
    Call<User> getUserById(@Path("id") int userId);

    /**
     * Get comments for a specific post
     */
    @GET("posts/{id}/comments")
    Call<List<Comment>> getCommentsForPost(@Path("id") int postId);

    /**
     * Get comments with query parameter
     */
    @GET("comments")
    Call<List<Comment>> getCommentsByPostId(@Query("postId") int postId);

    // ========== POST REQUESTS ==========

    /**
     * Create a new post - POST with @Body annotation
     */
    @POST("posts")
    Call<Post> createPost(@Body Post post);

    /**
     * Create post using form data - @FormUrlEncoded example
     */
    @FormUrlEncoded
    @POST("posts")
    Call<Post> createPostWithFormData(@Field("title") String title,
                                    @Field("body") String body,
                                    @Field("userId") int userId);

    /**
     * Create post using FieldMap for dynamic form data
     */
    @FormUrlEncoded
    @POST("posts")
    Call<Post> createPostWithFieldMap(@FieldMap Map<String, String> fields);

    /**
     * Create a comment
     */
    @POST("comments")
    Call<Comment> createComment(@Body Comment comment);

    // ========== PUT REQUESTS ==========

    /**
     * Update entire post - PUT request
     */
    @PUT("posts/{id}")
    Call<Post> updatePost(@Path("id") int id, @Body Post post);

    /**
     * Update post with form data
     */
    @FormUrlEncoded
    @PUT("posts/{id}")
    Call<Post> updatePostWithFormData(@Path("id") int id,
                                    @Field("title") String title,
                                    @Field("body") String body,
                                    @Field("userId") int userId);

    // ========== PATCH REQUESTS ==========

    /**
     * Partially update post - PATCH request
     */
    @PATCH("posts/{id}")
    Call<Post> patchPost(@Path("id") int id, @Body Post post);

    // ========== DELETE REQUESTS ==========

    /**
     * Delete a post
     */
    @DELETE("posts/{id}")
    Call<Void> deletePost(@Path("id") int id);

    /**
     * Delete a comment
     */
    @DELETE("comments/{id}")
    Call<Void> deleteComment(@Path("id") int id);

    // ========== ADDITIONAL ENDPOINTS FOR LEARNING ==========

    /**
     * Get albums (additional JSONPlaceholder endpoint)
     */
    @GET("albums")
    Call<List<Object>> getAllAlbums();

    /**
     * Get photos (additional JSONPlaceholder endpoint)
     */
    @GET("photos")
    Call<List<Object>> getAllPhotos();

    /**
     * Get todos (additional JSONPlaceholder endpoint)
     */
    @GET("todos")
    Call<List<Object>> getAllTodos();
}
