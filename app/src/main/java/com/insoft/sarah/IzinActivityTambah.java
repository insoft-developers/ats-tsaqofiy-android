package com.insoft.sarah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.insoft.sarah.json.IzinTambahRequestJson;
import com.insoft.sarah.json.IzinTambahResponseJson;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;

public class IzinActivityTambah extends AppCompatActivity {

    private EditText tglawal, tglakhir, keterangan;
    private Spinner jenisizin;
    private ImageView fotobukti;
    private Button btnsimpan;
    private SessionManager sessionManager;
    private RegisterAPI registerAPI;
    private String mCurrentPhotoPath;
    byte[] imageByteArray;
    Bitmap decoded;
    String[] spinnerjenis;
    private Bitmap mImageBitmap;
    private Calendar myCalendar;
    private ProgressBar loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_izin_tambah);
        myCalendar = Calendar.getInstance();
        registerAPI = UtilsAPI.getApiService();
        sessionManager = new SessionManager(this);
        loading = findViewById(R.id.loading);
        tglawal = findViewById(R.id.tglizinawal);
        tglakhir = findViewById(R.id.tglizinakhir);
        keterangan = findViewById(R.id.keterangan);
        jenisizin = findViewById(R.id.jenisizin);
        fotobukti = findViewById(R.id.fotobukti);
        btnsimpan = findViewById(R.id.btnsimpan);
        spinnerjenis = getResources().getStringArray(R.array.jenistype);
        initspinner();
        inittanggalpicker();

        fotobukti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectimage();
            }
        });

        btnsimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tanggalawal = tglawal.getText().toString();
                String tanggalakhir = tglakhir.getText().toString();
                String jenis = jenisizin.getSelectedItem().toString();
                String ket = keterangan.getText().toString();

                if(tanggalawal.isEmpty()) {
                    tglawal.setError("Tanggal Awal Tidak Boleh Kosong...!");
                } else if (tanggalakhir.isEmpty()) {
                    tglakhir.setError("Tanggal Akhir Tidak Boleh Kosong...!");
                } else if(jenis.isEmpty()) {
                    Toast.makeText(IzinActivityTambah.this, "Jenis Izin Belum Dipilih...!", Toast.LENGTH_SHORT).show();
                } else if(ket.isEmpty()) {
                    keterangan.setError("Keterangan Masih Belum Diisi...!");
                } else {
                    simpandata();
                }
            }
        });

    }

    private void simpandata() {
        loading.setVisibility(View.VISIBLE);
        HashMap<String,String> users = sessionManager.getSessionData();
        String strid = users.get(sessionManager.ID);
        int iduser = Integer.parseInt(strid);
        IzinTambahRequestJson param = new IzinTambahRequestJson();
        param.setIdguru(iduser);
        param.setAwal(tglawal.getText().toString());
        param.setAkhir(tglakhir.getText().toString());
        param.setJenis(jenisizin.getSelectedItem().toString());
        param.setKeterangan(keterangan.getText().toString());
        if(imageByteArray == null) {
            param.setBukti("");
        } else {
            param.setBukti(getStringImage(decoded));
        }

        registerAPI.tambahizin(param).enqueue(new Callback<IzinTambahResponseJson>() {
            @Override
            public void onResponse(Call<IzinTambahResponseJson> call, retrofit2.Response<IzinTambahResponseJson> response) {
                loading.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    String res = response.body().getResultcode();
                    if(res.equalsIgnoreCase("00")) {
                        Intent intent = new Intent(IzinActivityTambah.this, IzinActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                    }
                } else {
                    Log.d("REs", response.toString());
                }
            }

            @Override
            public void onFailure(Call<IzinTambahResponseJson> call, Throwable t) {
                loading.setVisibility(View.GONE);
                Toast.makeText(IzinActivityTambah.this, "System error: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });

    }

    private void selectimage() {
        if (check_ReadStoragepermission()) {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 100);
        }
    }


    private boolean check_ReadStoragepermission() {
        if (ContextCompat.checkSelfPermission(this.getApplicationContext(),
                Manifest.permission.READ_EXTERNAL_STORAGE)
                == PackageManager.PERMISSION_GRANTED) {
            return true;
        } else {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                            200);
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            }
        }
        return false;
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {

            if (requestCode == 100 ) {

                Uri selectedImage = data.getData();
                InputStream imageStream = null;
                try {
                    imageStream = this.getContentResolver().openInputStream(Objects.requireNonNull(selectedImage));
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
                final Bitmap imagebitmap = BitmapFactory.decodeStream(imageStream);
                String path = getPath(selectedImage);
                Matrix matrix = new Matrix();
                ExifInterface exif;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    try {
                        exif = new ExifInterface(path);
                        int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                        switch (orientation) {
                            case ExifInterface.ORIENTATION_ROTATE_90:
                                matrix.postRotate(90);
                                break;
                            case ExifInterface.ORIENTATION_ROTATE_180:
                                matrix.postRotate(180);
                                break;
                            case ExifInterface.ORIENTATION_ROTATE_270:
                                matrix.postRotate(270);
                                break;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }


                Bitmap rotatedBitmap = Bitmap.createBitmap(imagebitmap, 0, 0, imagebitmap.getWidth(), imagebitmap.getHeight(), matrix, true);
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                rotatedBitmap.compress(Bitmap.CompressFormat.JPEG, 90, baos);
                fotobukti.setImageBitmap(rotatedBitmap);
                imageByteArray = baos.toByteArray();
                decoded = BitmapFactory.decodeStream(new ByteArrayInputStream(baos.toByteArray()));

            }

        }
    }

    public String getPath(Uri uri) {
        String result = null;
        String[] proj = {MediaStore.Images.Media.DATA};
        Cursor cursor = this.getContentResolver().query(uri, proj, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int column_index = cursor.getColumnIndexOrThrow(proj[0]);
                result = cursor.getString(column_index);
            }
            cursor.close();
        }
        if (result == null) {
            result = "Not found";
        }
        return result;
    }


    public String getStringImage(Bitmap bmp) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bmp = Bitmap.createScaledBitmap(bmp, 512, 512, false);
        bmp.compress(Bitmap.CompressFormat.JPEG, 80, baos);
        imageByteArray = baos.toByteArray();
        return Base64.encodeToString(imageByteArray, Base64.DEFAULT);
    }


    private void initspinner() {
        ArrayAdapter<String> spnjenis = new ArrayAdapter<>(this, R.layout.spinner, spinnerjenis);
        spnjenis.setDropDownViewResource(R.layout.spinner);
        jenisizin.setAdapter(spnjenis);
        jenisizin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view,
                                       int position, long id) {
                if (position == 0) {
                    ((TextView) parent.getChildAt(0)).setTextColor(getResources().getColor(R.color.primary_text_light));
                    ((TextView) parent.getChildAt(0)).setTextSize(14);

                } else {
                    ((TextView) parent.getChildAt(0)).setTextColor(getResources().getColor(R.color.black));
                    ((TextView) parent.getChildAt(0)).setTextSize(14);

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void inittanggalpicker(){
        DatePickerDialog.OnDateSetListener dateawal = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                isiawal();
            }
        };

        DatePickerDialog.OnDateSetListener dateakhir = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int monthOfYear,
                                  int dayOfMonth) {
                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                isiakhir();
            }
        };

        tglawal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                new DatePickerDialog(IzinActivityTambah.this, dateawal, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        tglakhir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                new DatePickerDialog(IzinActivityTambah.this, dateakhir, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
    }

    private void isiawal() {
        String myFormat = "yyyy-MM-dd"; //In which you need put here
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        tglawal.setText(sdf.format(myCalendar.getTime()));

    }

    private void isiakhir() {
        String myFormat = "yyyy-MM-dd"; //In which you need put here
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        tglakhir.setText(sdf.format(myCalendar.getTime()));

    }
}