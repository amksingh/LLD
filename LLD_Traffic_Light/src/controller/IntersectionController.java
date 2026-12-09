package controller;

import service.IntersectionService;

public class IntersectionController {

    private IntersectionService intersectionService;

    public IntersectionController(IntersectionService intersectionService) {
        this.intersectionService = intersectionService;
    }

    public void createIntersection(int id, String name){
        System.out.println("creating the intersection");
        intersectionService.createIntersection(id, name);
    }
}
