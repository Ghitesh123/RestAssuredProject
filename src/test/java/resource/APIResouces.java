package resource;

public enum APIResouces {

	AddPlaceAPI("/maps/api/place/add/json"),
	GetPlaceAPI("/maps/api/place/get/json"),
	DeletePlaceAPI("/maps/api/place/delete/json");

	private String resouce;

	    APIResouces(String resouce) {
        this.resouce=resouce;
        }
	    
	    public String getResouce() {
	    	return this.resouce;
	    }
}
