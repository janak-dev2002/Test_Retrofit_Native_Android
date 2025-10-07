package com.example.testretrofit;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.testretrofit.adapter.PostAdapter;
import com.example.testretrofit.api.JsonPlaceholderApi;
import com.example.testretrofit.model.Post;
import com.example.testretrofit.model.User;
import com.example.testretrofit.network.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * MainActivity - Comprehensive Retrofit Learning Project
 *
 * This activity demonstrates:
 * 1. GET requests (single and multiple)
 * 2. POST requests (creating new data)
 * 3. PUT requests (full updates)
 * 4. PATCH requests (partial updates)
 * 5. DELETE requests
 * 6. Error handling
 * 7. Response processing
 * 8. RecyclerView integration
 * 9. Proper callback management
 */
public class MainActivity extends AppCompatActivity implements PostAdapter.OnPostClickListener {

    private static final String TAG = "MainActivity";

    // UI Components
    private RecyclerView recyclerView;
    private PostAdapter postAdapter;
    private TextView statusTextView;

    // Retrofit API Service
    private JsonPlaceholderApi apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupRecyclerView();
        setupButtonClickListeners();
        initializeRetrofit();
    }

    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        recyclerView = findViewById(R.id.recycler_view);
        statusTextView = findViewById(R.id.tv_status);
    }

    /**
     * Setup RecyclerView with adapter and layout manager
     */
    private void setupRecyclerView() {
        postAdapter = new PostAdapter();
        postAdapter.setOnPostClickListener(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(postAdapter);
        recyclerView.setHasFixedSize(true);
    }

    /**
     * Initialize Retrofit API service
     */
    private void initializeRetrofit() {
        apiService = RetrofitClient.getInstance().getApiService();
        updateStatus("Retrofit initialized. Ready to make API calls!");
    }

    /**
     * Setup click listeners for all buttons
     */
    private void setupButtonClickListeners() {
        // GET All Posts
        findViewById(R.id.btn_get_posts).setOnClickListener(v -> getAllPosts());

        // GET Post by ID
        findViewById(R.id.btn_get_post_by_id).setOnClickListener(v -> getPostById(1));

        // POST Create Post
        findViewById(R.id.btn_create_post).setOnClickListener(v -> createNewPost());

        // PUT Update Post
        findViewById(R.id.btn_update_post).setOnClickListener(v -> updatePost());

        // PATCH Post
        findViewById(R.id.btn_patch_post).setOnClickListener(v -> patchPost());

        // DELETE Post
        findViewById(R.id.btn_delete_post).setOnClickListener(v -> deletePost(1));

        // GET Users
        findViewById(R.id.btn_get_users).setOnClickListener(v -> getAllUsers());

        // Clear Results
        findViewById(R.id.btn_clear_results).setOnClickListener(v -> clearResults());
    }

    /**
     * DEMONSTRATION: GET Request - Fetch all posts
     * This demonstrates basic GET request with List response
     */
    private void getAllPosts() {
        updateStatus("Fetching all posts...");

        Call<List<Post>> call = apiService.getAllPosts();
        call.enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Post> posts = response.body();
                    postAdapter.setPosts(posts);
                    updateStatus("SUCCESS: Loaded " + posts.size() + " posts");
                    Log.d(TAG, "Posts loaded: " + posts.size());
                } else {
                    updateStatus("ERROR: Failed to load posts - " + response.code());
                    Log.e(TAG, "Failed to load posts: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
                showToast("Network error occurred");
            }
        });
    }

    /**
     * DEMONSTRATION: GET Request with Path Parameter
     * This demonstrates @Path annotation usage
     */
    private void getPostById(int postId) {
        updateStatus("Fetching post with ID: " + postId);

        Call<Post> call = apiService.getPostById(postId);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post post = response.body();
                    postAdapter.clearPosts();
                    postAdapter.addPost(post);
                    updateStatus("SUCCESS: Loaded post ID " + post.getId());
                    Log.d(TAG, "Post loaded: " + post.getTitle());
                } else {
                    updateStatus("ERROR: Post not found - " + response.code());
                    Log.e(TAG, "Post not found: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
            }
        });
    }

    /**
     * DEMONSTRATION: POST Request - Create new post
     * This demonstrates @Body annotation and POST method
     */
    private void createNewPost() {
        updateStatus("Creating new post...");

        // Create a new post object
        Post newPost = new Post(1, "My New Post Title", "This is the body of my new post created via Retrofit POST request.");

        Call<Post> call = apiService.createPost(newPost);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post createdPost = response.body();
                    postAdapter.clearPosts();
                    postAdapter.addPost(createdPost);
                    updateStatus("SUCCESS: Post created with ID " + createdPost.getId());
                    Log.d(TAG, "Post created: " + createdPost.getTitle());
                    showToast("Post created successfully!");
                } else {
                    updateStatus("ERROR: Failed to create post - " + response.code());
                    Log.e(TAG, "Failed to create post: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
            }
        });
    }

    /**
     * DEMONSTRATION: PUT Request - Full update
     * This demonstrates @PUT annotation for complete resource update
     */
    private void updatePost() {
        updateStatus("Updating post with PUT request...");

        // Create updated post data
        Post updatedPost = new Post(1, "Updated Post Title", "This post has been updated using PUT request.");
        updatedPost.setId(1); // Setting ID for update

        Call<Post> call = apiService.updatePost(1, updatedPost);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post updated = response.body();
                    postAdapter.clearPosts();
                    postAdapter.addPost(updated);
                    updateStatus("SUCCESS: Post updated via PUT");
                    Log.d(TAG, "Post updated: " + updated.getTitle());
                    showToast("Post updated successfully!");
                } else {
                    updateStatus("ERROR: Failed to update post - " + response.code());
                    Log.e(TAG, "Failed to update post: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
            }
        });
    }

    /**
     * DEMONSTRATION: PATCH Request - Partial update
     * This demonstrates @PATCH annotation for partial resource update
     */
    private void patchPost() {
        updateStatus("Updating post with PATCH request...");

        // Create post with only fields to update
        Post patchPost = new Post();
        patchPost.setTitle("Patched Title Only");

        Call<Post> call = apiService.patchPost(1, patchPost);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post patched = response.body();
                    postAdapter.clearPosts();
                    postAdapter.addPost(patched);
                    updateStatus("SUCCESS: Post patched");
                    Log.d(TAG, "Post patched: " + patched.getTitle());
                    showToast("Post patched successfully!");
                } else {
                    updateStatus("ERROR: Failed to patch post - " + response.code());
                    Log.e(TAG, "Failed to patch post: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
            }
        });
    }

    /**
     * DEMONSTRATION: DELETE Request
     * This demonstrates @DELETE annotation
     */
    private void deletePost(int postId) {
        updateStatus("Deleting post ID: " + postId);

        Call<Void> call = apiService.deletePost(postId);
        call.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    updateStatus("SUCCESS: Post deleted");
                    Log.d(TAG, "Post deleted successfully");
                    showToast("Post deleted successfully!");
                    postAdapter.clearPosts();
                } else {
                    updateStatus("ERROR: Failed to delete post - " + response.code());
                    Log.e(TAG, "Failed to delete post: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
            }
        });
    }

    /**
     * DEMONSTRATION: GET Request for different endpoint
     * This demonstrates working with different data models
     */
    private void getAllUsers() {
        updateStatus("Fetching all users...");

        Call<List<User>> call = apiService.getAllUsers();
        call.enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<User> users = response.body();
                    updateStatus("SUCCESS: Loaded " + users.size() + " users (check logs for details)");
                    Log.d(TAG, "Users loaded: " + users.size());

                    // Log user details
                    for (User user : users) {
                        Log.d(TAG, "User: " + user.getName() + " (" + user.getEmail() + ")");
                    }

                    showToast("Check logs for user details");
                    postAdapter.clearPosts(); // Clear posts view
                } else {
                    updateStatus("ERROR: Failed to load users - " + response.code());
                    Log.e(TAG, "Failed to load users: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                updateStatus("NETWORK ERROR: " + t.getMessage());
                Log.e(TAG, "Network error: " + t.getMessage(), t);
            }
        });
    }

    /**
     * Clear all results from RecyclerView
     */
    private void clearResults() {
        postAdapter.clearPosts();
        updateStatus("Results cleared");
    }

    /**
     * Update status text
     */
    private void updateStatus(String message) {
        statusTextView.setText(message);
        Log.i(TAG, "Status: " + message);
    }

    /**
     * Show toast message
     */
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    // PostAdapter.OnPostClickListener implementation
    @Override
    public void onPostClick(Post post, int position) {
        showToast("Clicked: " + post.getTitle());
        Log.d(TAG, "Post clicked: " + post.getId() + " - " + post.getTitle());
    }

    @Override
    public void onPostLongClick(Post post, int position) {
        showToast("Long clicked: " + post.getTitle());
        Log.d(TAG, "Post long clicked: " + post.getId() + " - " + post.getTitle());

        // Example: Could open detail view or show context menu
        updateStatus("Long pressed on post ID: " + post.getId());
    }
}