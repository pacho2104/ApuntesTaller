package com.example.Product.constans;

public class RoutesConstant {

     private RoutesConstant() {
        // Evita que se instancie esta clase
    }

    // Prefijo base
    public static final String API_BASE = "/api";

    // Endpoints principales


    public static final String PRODUCT = API_BASE + "/custom";
    public static final String PRODUCT_GET_ALL ="/get-all";
    public static final String PRODUCT_GET_ID ="/get-by-id/{id}";
    public static final String PRODUCT_UPDATE ="/update/{id}";
    public static final String PRODUCT_DELETE ="/delete/{id}";
    public static final String PRODUCT_REGISTER = "/register"; 
    //public static final String CUSTOM_LOGIN = "/login";  
    

    //public static final String USERS = API_BASE + "/users";
    //public static final String ROLES = API_BASE + "/roles";
    //public static final String ACCESS = API_BASE + "/access";
    
}
