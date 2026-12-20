package com.springbootintuwaiqbootcamp.projecttrackersystem.Controller;

import com.springbootintuwaiqbootcamp.projecttrackersystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.projecttrackersystem.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project-tracker")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();
    private int nextID = 1;

    @PostMapping("/add-project")
    public ApiResponse addProject(@RequestBody Project project){
        project.setID(String.valueOf(nextID));
        projects.add(project);
        nextID++;
        return new ApiResponse("Added successfully");
    }

    @GetMapping("/projects")
    public ArrayList<Project> getProjects(){
        return projects;
    }

    @PutMapping("/update-project/{index}")
    public ApiResponse updateProject(@PathVariable int index,@RequestBody Project project){
        try {
            project.setID(projects.get(index).getID());
            projects.set(index, project);
            return new ApiResponse("Updated successfully");
        }catch (IndexOutOfBoundsException e){
            return new ApiResponse(e.getMessage());
        }
    }

    @DeleteMapping("/delete-project/{index}")
    public ApiResponse deleteProject(@PathVariable int index){
        try {
            projects.remove(index);
            return new ApiResponse("Deleted successfully");
        }catch (IndexOutOfBoundsException e){
            return new ApiResponse(e.getMessage());
        }

    }

    @PutMapping("/change-project-status/{index}")
    public ApiResponse changeStatus(@PathVariable int index){
        try {
            projects.get(index).setStatus(!projects.get(index).isStatus());
            return new ApiResponse("Changed status successfully");
        }catch (IndexOutOfBoundsException e){
            return new ApiResponse(e.getMessage());
        }
    }

    @GetMapping("/project-by-title/{title}")
    public Project searchBytitle(@PathVariable String title){
        for (Project project : projects){
            if (project.getTitle().equalsIgnoreCase(title)){
                return project;
            }
        }
        return null;
    }

    @GetMapping("/projects/by-company-name/{companyName}")
    public ArrayList<Project> getCompanyProjects(@PathVariable String companyName){
        ArrayList<Project> companyProjects = new ArrayList<>();

        for (Project project : projects){
            if (project.getCompanyName().equalsIgnoreCase(companyName)){
                companyProjects.add(project);
            }
        }
        return companyProjects;
        }


    }

