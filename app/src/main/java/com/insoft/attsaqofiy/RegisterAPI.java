package com.insoft.attsaqofiy;

import com.insoft.attsaqofiy.json.CekinRequestJson;
import com.insoft.attsaqofiy.json.CekinResponseJson;
import com.insoft.attsaqofiy.json.CekoutRequestJson;
import com.insoft.attsaqofiy.json.CekoutResponseJson;
import com.insoft.attsaqofiy.json.IzinDetailRequestJson;
import com.insoft.attsaqofiy.json.IzinDetailResponseJson;
import com.insoft.attsaqofiy.json.IzinEditRequestJson;
import com.insoft.attsaqofiy.json.IzinEditResponseJson;
import com.insoft.attsaqofiy.json.IzinHapusRequestJson;
import com.insoft.attsaqofiy.json.IzinHapusResponseJson;
import com.insoft.attsaqofiy.json.IzinListRequestJson;
import com.insoft.attsaqofiy.json.IzinListResponseJson;
import com.insoft.attsaqofiy.json.IzinTambahRequestJson;
import com.insoft.attsaqofiy.json.IzinTambahResponseJson;
import com.insoft.attsaqofiy.json.JadwalRequestJson;
import com.insoft.attsaqofiy.json.JadwalResponseJson;
import com.insoft.attsaqofiy.json.KeluarRequestJson;
import com.insoft.attsaqofiy.json.KeluarResponseJson;
import com.insoft.attsaqofiy.json.LoginRequestJson;
import com.insoft.attsaqofiy.json.LoginResponseJson;
import com.insoft.attsaqofiy.json.MonitoringResponseJson;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface RegisterAPI {
    @Headers("Content-Type: application/json")

    @GET("dashboard")
    Call<MonitoringResponseJson> dashboard();

    @POST("loginguru")
    Call<LoginResponseJson> loginguru(@Body LoginRequestJson param);

    @POST("liststudi")
    Call<JadwalResponseJson> liststudi(@Body JadwalRequestJson param);

    @GET("listtidakmasuk")
    Call<JadwalResponseJson> listimpal();

    @POST("listmasuk")
    Call<KeluarResponseJson> listkeluar(@Body KeluarRequestJson param);



    @POST("masuk")
    Call<CekinResponseJson> cekin(@Body CekinRequestJson param);

    @POST("keluar")
    Call<CekoutResponseJson> cekout(@Body CekoutRequestJson param);

    @POST("impal")
    Call<CekinResponseJson> impal(@Body CekinRequestJson param);

    @POST("izinapprove")
    Call<IzinHapusResponseJson> izinapprove (@Body IzinHapusRequestJson param);

    @POST("izinedit")
    Call<IzinEditResponseJson> izinedit (@Body IzinEditRequestJson param);

    @POST("izindetail")
    Call<IzinDetailResponseJson> izindetail (@Body IzinDetailRequestJson param);

    @POST("izinhapus")
    Call<IzinHapusResponseJson> izinhapus (@Body IzinHapusRequestJson param);

    @POST("izinlist")
    Call<IzinListResponseJson> izinlist (@Body IzinListRequestJson param);

    @POST("tambahizin")
    Call<IzinTambahResponseJson> tambahizin (@Body IzinTambahRequestJson param);

    @POST("updateizin")
    Call<IzinTambahResponseJson> updateizin (@Body IzinTambahRequestJson param);
}
