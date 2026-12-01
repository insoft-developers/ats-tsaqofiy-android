package com.insoft.sarah;

import com.insoft.sarah.json.AmbilImpalRequestJson;
import com.insoft.sarah.json.AmbilImpalResponseJson;
import com.insoft.sarah.json.CekStatusMasukRequestJson;
import com.insoft.sarah.json.CekStatusMasukResponseJson;
import com.insoft.sarah.json.CekinRequestJson;
import com.insoft.sarah.json.CekinResponseJson;
import com.insoft.sarah.json.CekoutRequestJson;
import com.insoft.sarah.json.CekoutResponseJson;
import com.insoft.sarah.json.ImpalResponseJson;
import com.insoft.sarah.json.ImpalSayaRequestJson;
import com.insoft.sarah.json.ImpalSayaResponseJson;
import com.insoft.sarah.json.IzinDetailRequestJson;
import com.insoft.sarah.json.IzinDetailResponseJson;
import com.insoft.sarah.json.IzinEditRequestJson;
import com.insoft.sarah.json.IzinEditResponseJson;
import com.insoft.sarah.json.IzinHapusRequestJson;
import com.insoft.sarah.json.IzinHapusResponseJson;
import com.insoft.sarah.json.IzinListRequestJson;
import com.insoft.sarah.json.IzinListResponseJson;
import com.insoft.sarah.json.IzinTambahRequestJson;
import com.insoft.sarah.json.IzinTambahResponseJson;
import com.insoft.sarah.json.JadwalAbsenResponseJson;
import com.insoft.sarah.json.JadwalRequestJson;
import com.insoft.sarah.json.JadwalResponseJson;
import com.insoft.sarah.json.KeluarRequestJson;
import com.insoft.sarah.json.KeluarResponseJson;
import com.insoft.sarah.json.LoginRequestJson;
import com.insoft.sarah.json.LoginResponseJson;
import com.insoft.sarah.json.MonitoringResponseJson;
import com.insoft.sarah.json.ProfilRequestJson;
import com.insoft.sarah.json.ProfilResponseJson;
import com.insoft.sarah.json.RiwayatAbsensiRequestJson;
import com.insoft.sarah.json.RiwayatAbsensiResponseJson;
import com.insoft.sarah.json.RiwayatImpalRequestJson;
import com.insoft.sarah.json.RiwayatImpalResponseJson;
import com.insoft.sarah.json.UbahPasswordRequestJson;
import com.insoft.sarah.json.UbahPasswordResponseJson;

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

    @GET("listjadwal")
    Call<JadwalAbsenResponseJson> listjadwal();

    @POST("cekstatusmasuk")
    Call<CekStatusMasukResponseJson> cekstatusmasuk(@Body CekStatusMasukRequestJson param);

    @GET("list_impal")
    Call<ImpalResponseJson> daftar_impal();

    @POST("ambil_impal")
    Call<AmbilImpalResponseJson> ambil_impal(@Body AmbilImpalRequestJson param);

    @POST("impal_saya")
    Call<ImpalSayaResponseJson> impal_saya(
            @Body ImpalSayaRequestJson param
    );


    @POST("riwayat_absensi")
    Call<RiwayatAbsensiResponseJson> riwayat_absensi(
            @Body RiwayatAbsensiRequestJson param
    );

    @POST("riwayat_impal")
    Call<RiwayatImpalResponseJson> riwayat_impal(
            @Body RiwayatImpalRequestJson param
    );

    @POST("ubah_password")
    Call<UbahPasswordResponseJson> ubah_password(
            @Body UbahPasswordRequestJson param
    );

    @POST("profil")
    Call<ProfilResponseJson> profil(
            @Body ProfilRequestJson param
    );


}
