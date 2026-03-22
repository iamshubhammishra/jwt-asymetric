package com.shubham.mishra.jwt_asymetric.dtos;

import lombok.Builder;
import lombok.NonNull;

@Builder
public record LoginRequest(@NonNull String userName, @NonNull String password){}
