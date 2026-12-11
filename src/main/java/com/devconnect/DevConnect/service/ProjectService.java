package com.devconnect.DevConnect.service;

import java.util.List;
import java.util.Map;

import com.devconnect.DevConnect.model.Project;

public interface ProjectService {
    
    public List<Project> getAllprojects();

    public Project getProjectById(Long id);

    public List<Project> getprojectBySkill(String skill);
  
    public List<Project> getProjectsByDevelopersId(Long id);
    
    public Project createProject(Project project);

    public Project replaceProject(Long id, Project project);

    public Project updateProjec(Long id, Map<String, Object> updateValues);
}
