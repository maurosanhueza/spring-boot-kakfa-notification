package com.maurosanhueza.notification.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
public record RequestMessageCreatedEvent(
        String message,
        String code
) {}
