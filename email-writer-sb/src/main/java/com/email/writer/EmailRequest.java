package com.email.writer;
import lombok.Builder;
import lombok.Data;//getter setter constructor

import java.util.Collection;
@Data
@Builder
public class EmailRequest {
    private String emailContent;
    private String tone;

}
