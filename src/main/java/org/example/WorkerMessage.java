package org.example;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor // for jackson
@AllArgsConstructor // for builder
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkerMessage {
    public int id;
    public String content;
}
