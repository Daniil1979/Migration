package ru.netology.migration.service;

import org.springframework.stereotype.Service;
import ru.netology.migration.model.Post;
import ru.netology.migration.repository.PostRepository;

import java.util.List;

@Service
public class PostService {
    private final PostRepository repository = new PostRepository();

    public List<Post> all() {
        return repository.all();
    }

    public Post getById(long id) {
        return repository.getById(id);
    }

    public Post save(Post post) {
        return repository.save(post);
    }

    public void removeById(long id) {
        repository.removeById(id);
    }
}