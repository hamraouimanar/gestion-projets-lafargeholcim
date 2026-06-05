package com.example.gestionusine.service;

import com.example.gestionusine.entity.Resource;
import java.util.List;

public interface ResourceService {

    List<Resource> getAllResources();

    Resource getResourceById(Long id);

    Resource saveResource(Resource resource);

    void deleteResource(Long id);
}