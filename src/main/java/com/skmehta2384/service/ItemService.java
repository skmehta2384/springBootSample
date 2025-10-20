package com.skmehta2384.springbootsample.service;

import com.skmehta2384.springbootsample.exception.ResourceNotFoundException;
import com.skmehta2384.springbootsample.model.Item;
import com.skmehta2384.springbootsample.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public List<Item> findAll() {
        return repo.findAll();
    }

    public Item findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Item not found with id " + id));
    }

    public Item create(Item item) {
        return repo.save(item);
    }

    public Item update(Long id, Item input) {
        Item existing = findById(id);
        existing.setName(input.getName());
        existing.setDescription(input.getDescription());
        return repo.save(existing);
    }

    public void delete(Long id) {
        Item existing = findById(id);
        repo.delete(existing);
    }
}
