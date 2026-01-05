package com.maurosanhueza.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
public record RequestMessageDTO (
        String message,
        String code
){}
