package Resources;

import Pojo.AddPlace;
import Pojo.Location;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestDataBuild {
    public AddPlace addPlacePayload(String name, String language, String address){
        AddPlace ad=new AddPlace();
        ad.setAccuracy(50);
        ad.setAddress(address);
        ad.setLanguage(language);
        ad.setName(name);
        ad.setPhone_number("(+91) 983 893 3937");
        ad.setWebsite("http://google.com");
        List<String> li=new ArrayList<String>();
        li.add("London");
        li.add("Paris");
        ad.setTypes(li);
        //or
        //
        ad.setTypes(Arrays.asList("shoe park", "shop"));
        ad.setLocation(new Location(-38.383494, 33.427362));
        //or
        //Location loc=new Location("-38.383494", "33.427362");
        //ad.setLocation(loc);
        //or
        Location loc=new Location();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);
        ad.setLocation(loc);
        return ad;
    }
}
