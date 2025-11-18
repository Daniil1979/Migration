package ru.netology.migration.repository;

import ru.netology.migration.exception.NotFoundException;
import ru.netology.migration.model.Post;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class PostRepository {
    private final ConcurrentHashMap<Long, Post> posts = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public List<Post> all() {
        return posts.values().stream()
                .filter(post -> !post.isRemoved())
                .collect(Collectors.toList());
    }

    public Post getById(long id) {
        final Post post = posts.get(id);
        if (post == null || post.isRemoved()) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
        return post;
    }

    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = idCounter.getAndIncrement();
            post.setId(newId);
            post.setRemoved(false);
            posts.put(newId, post);
        } else {
            final Post existing = posts.get(post.getId());
            if (existing == null || existing.isRemoved()) {
                throw new NotFoundException("Post with id=" + post.getId() + " does not exist or is deleted");
            }
            existing.setContent(post.getContent());
            posts.put(existing.getId(), existing);
            return existing;
        }
        return post;
    }

    public void removeById(long id) {
        final Post post = posts.get(id);
        if (post == null || post.isRemoved()) {
            throw new NotFoundException("Post with id=" + id + " not found");
        }
        post.setRemoved(true);
    }
}