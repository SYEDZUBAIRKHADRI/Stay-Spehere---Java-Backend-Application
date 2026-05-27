
package com.zubair.hotelhunt.advices;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {

    private boolean success;
    private String message;
    private int status;
    private String path;
    private LocalDateTime timestamp;
}