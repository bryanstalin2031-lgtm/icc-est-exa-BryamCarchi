package controllers;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.SofwareProject;

public class ProjectController {
  public Set<SofwareProject> filterAndOrderProjects(List<SofwareProject> projects, double minimunWordLoad){
    Set<SofwareProject> pf = new TreeSet<>((p1, p2)->{
      int proyectoComparable = Double.compare(p2.getWordload(), p1.getWordload());
      if(proyectoComparable != 0){
        return proyectoComparable;
      }else{
        return p1.getProjectCode().compareToIgnoreCase(p2.getProjectCode());
      }
    });
    for(SofwareProject project : projects){
      if(project.getWordload() >= minimunWordLoad);
      pf.add(project);
    }
    return pf;
    
  }
  public List<SofwareProject> classifyAndExtractProjects(List<SofwareProject> projects, String requestedCategory){
    Map<String, Set<Double>> cEP = new TreeMap<>();
    cEP.put("CRITICAL", new TreeSet<>());
    cEP.put("STANDARD", new TreeSet<>());
    cEP.put("SMALL", new TreeSet<>());

    for(SofwareProject project : projects){

      
      if(project.getWordload() >= 900 && project.getPendingTasks()){
        cEP.get("CRITICAL").add((double) project.getPriority());
        if()

      }
    }

  }
}
