package com.insoft.sarah;

public class UtilsAPI {

//    public static final String BASE_ROOT_URL = "http://192.168.0.105/pesantren/index.php/api/Login/";
//    public static final String BASE_URL = "http://absensi.ats-tsaqofiy.my.id/";
    public static final String BASE_URL = "http://absensi.sarah-school.my.id/";
    public static final String BASE_ROOT_URL = BASE_URL+"index.php/api/login/";

    public static RegisterAPI getApiService() {
        return RetrofitClient.getClient(BASE_ROOT_URL).create(RegisterAPI.class);
    }

}
