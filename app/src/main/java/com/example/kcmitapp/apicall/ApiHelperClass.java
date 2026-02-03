package com.example.kcmitapp.apicall;

import com.example.kcmitapp.apicall.entity.UserListResponseDto;
import com.example.kcmitapp.apicall.entity.reqiest.CreateUserResponse;
import com.example.kcmitapp.apicall.entity.reqiest.UserCreateRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiHelperClass {
    @GET("users/list")
    Call<UserListResponseDto> getAllUserList();

    @POST("users/create")
    Call<CreateUserResponse> createUser(@Body UserCreateRequest createRequest);
}
