package model;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private int id;
    private String name;
    private String loc;
    private List<MenuItem> menu;
    private static int idCounter =0;

    public Restaurant(String name, String loc) {
        id = idCounter++;
        this.name = name;
        this.loc = loc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }
    public void addMenu(MenuItem item){
        if(menu==null)
            menu=new ArrayList<>();
        menu.add(item);
    }
}
