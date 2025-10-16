package com.mht_learning.mht_learning.type;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse <T> {
    private Integer code;

    private String message;

    private T data;

    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<>(0, "success", data);
    }

    public static <T> ApiResponse<T> success(T data, String message){
        return new ApiResponse<>(0, message, data);
    }

    public static <T> ApiResponse<T> error(){
        return new ApiResponse<>(-1, "error", null);
    }

    public static <T> ApiResponse<T> error(String message){
        return new ApiResponse<>(-1, message, null);
    }


}
