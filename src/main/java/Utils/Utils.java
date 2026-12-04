package Utils;

import DriverManager.PlaywrightManager;

public class Utils {

    public static void navigateTo(String url){
        PlaywrightManager.getPage().navigate(url);
    }
}
