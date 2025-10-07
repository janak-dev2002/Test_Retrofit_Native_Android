package com.example.testretrofit.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.testretrofit.R;
import com.example.testretrofit.model.Post;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter for displaying Posts
 * Demonstrates proper ViewHolder pattern and data binding
 */
public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    private List<Post> posts;
    private OnPostClickListener listener;

    // Interface for handling item clicks
    public interface OnPostClickListener {
        void onPostClick(Post post, int position);
        void onPostLongClick(Post post, int position);
    }

    public PostAdapter() {
        this.posts = new ArrayList<>();
    }

    public PostAdapter(List<Post> posts) {
        this.posts = posts != null ? posts : new ArrayList<>();
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post post = posts.get(position);
        holder.bind(post);
    }

    @Override
    public int getItemCount() {
        return posts.size();
    }

    // Method to update the entire list
    public void setPosts(List<Post> posts) {
        this.posts = posts != null ? posts : new ArrayList<>();
        notifyDataSetChanged();
    }

    // Method to add new posts
    public void addPosts(List<Post> newPosts) {
        if (newPosts != null) {
            int startPosition = this.posts.size();
            this.posts.addAll(newPosts);
            notifyItemRangeInserted(startPosition, newPosts.size());
        }
    }

    // Method to add single post
    public void addPost(Post post) {
        if (post != null) {
            this.posts.add(post);
            notifyItemInserted(this.posts.size() - 1);
        }
    }

    // Method to remove post
    public void removePost(int position) {
        if (position >= 0 && position < posts.size()) {
            posts.remove(position);
            notifyItemRemoved(position);
        }
    }

    // Method to update single post
    public void updatePost(int position, Post post) {
        if (position >= 0 && position < posts.size() && post != null) {
            posts.set(position, post);
            notifyItemChanged(position);
        }
    }

    // Method to clear all posts
    public void clearPosts() {
        int size = posts.size();
        posts.clear();
        notifyItemRangeRemoved(0, size);
    }

    // Get post at position
    public Post getPost(int position) {
        if (position >= 0 && position < posts.size()) {
            return posts.get(position);
        }
        return null;
    }

    // Set click listener
    public void setOnPostClickListener(OnPostClickListener listener) {
        this.listener = listener;
    }

    // ViewHolder class
    class PostViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;
        private TextView bodyTextView;
        private TextView userIdTextView;
        private TextView postIdTextView;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.tv_post_title);
            bodyTextView = itemView.findViewById(R.id.tv_post_body);
            userIdTextView = itemView.findViewById(R.id.tv_user_id);
            postIdTextView = itemView.findViewById(R.id.tv_post_id);

            // Set click listeners
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onPostClick(posts.get(position), position);
                }
            });

            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onPostLongClick(posts.get(position), position);
                    return true;
                }
                return false;
            });
        }

        public void bind(Post post) {
            titleTextView.setText(post.getTitle());
            bodyTextView.setText(post.getBody());
            userIdTextView.setText("User ID: " + post.getUserId());
            postIdTextView.setText("Post ID: " + post.getId());
        }
    }
}
