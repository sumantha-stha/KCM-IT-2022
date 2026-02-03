package com.example.kcmitapp.apicall;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.kcmitapp.R;
import com.example.kcmitapp.apicall.entity.UserListResponseDto;
import com.example.kcmitapp.apicall.entity.reqiest.CreateUserResponse;
import com.example.kcmitapp.apicall.entity.reqiest.UserCreateRequest;
import com.google.android.material.snackbar.Snackbar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class ApiExampleActivity extends AppCompatActivity {
    Button buttonGet, buttonPost;

    Retrofit retrofit;

    ApiHelperClass apiHelperClass;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api_example);

        buttonGet = findViewById(R.id.buttonGet);
        buttonPost = findViewById(R.id.buttonPost);

        retrofit = ApiService.getInstance();

        apiHelperClass = retrofit.create(ApiHelperClass.class);

        buttonGet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getUserList();
            }
        });


        buttonPost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                postUser();
            }
        });
    }

    private void postUser() {
        UserCreateRequest userCreateRequest = new UserCreateRequest("Suman Shrestha",
                "suma@gmail.com", "9843223355", "2026-02-02T01:54:45.598Z", "Male");

        Call<CreateUserResponse> creatUserCall = apiHelperClass.createUser(userCreateRequest);
        creatUserCall.enqueue(new Callback<CreateUserResponse>() {
            @Override
            public void onResponse(Call<CreateUserResponse> call, Response<CreateUserResponse> response) {
                if (response.isSuccessful() && response.code() == 200) {
                    CreateUserResponse userResponse = response.body();

                    Toast.makeText(ApiExampleActivity.this, userResponse.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CreateUserResponse> call, Throwable t) {
                Log.e("TAG", "onFailure: error occured " + t.getLocalizedMessage());

                Toast.makeText(ApiExampleActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getUserList() {

        Call<UserListResponseDto> call = apiHelperClass.getAllUserList();
        //Loading start
        call.enqueue(new Callback<UserListResponseDto>() {
            @Override
            public void onResponse(Call<UserListResponseDto> call, Response<UserListResponseDto> response) {
                if (response.code() == 200 && response.isSuccessful()) {
                    // API call is successfull

                    Toast.makeText(ApiExampleActivity.this, "API Call successfull", Toast.LENGTH_SHORT).show();

                    Log.i("TAG", "onResponse: responseBody " + response.body());
                    UserListResponseDto userListResponseDto = response.body();

                    for (int i = 0; i < response.body().getData().size(); i++) {
                        Log.i("TAG", "onResponse: full Name " + userListResponseDto.getData().get(i).getFullName());
                        Log.i("TAG", "onResponse: email " + userListResponseDto.getData().get(i).getEmail());
                        Log.i("TAG", "onResponse: phone number" + userListResponseDto.getData().get(i).getPhoneNumber());
                    }

                    Log.i("TAG", "onResponse: converted " + userListResponseDto.getData().get(1).getFullName());


                }
            }

            @Override
            public void onFailure(Call<UserListResponseDto> call, Throwable t) {
                Log.e("TAG", "onFailure: error occured " + t.getLocalizedMessage());

                Toast.makeText(ApiExampleActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
