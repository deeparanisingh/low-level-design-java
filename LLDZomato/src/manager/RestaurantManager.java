package manager;

import model.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestaurantManager {
    private List<Restaurant> restaurants;
    private static RestaurantManager instance = null;

    private RestaurantManager() { }

    public static RestaurantManager getInstance() {
        if(instance==null)
            instance = new RestaurantManager();
        return instance;
    }
    public void addRestaurant(Restaurant restaurant){
        if(restaurants==null)
            restaurants=new ArrayList<>();
        restaurants.add(restaurant);
    }
    public List<Restaurant> searchByLoc(String loc){
        List<Restaurant> res = new ArrayList<>();
        for(Restaurant restaurant : restaurants){
            if(restaurant.getLoc().equalsIgnoreCase(loc))
                res.add(restaurant);
        }
        return res;
    }
}
