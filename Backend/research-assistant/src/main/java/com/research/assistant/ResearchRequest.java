package com.research.assistant;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ResearchRequest {

    private String content;
    private String operation;

    public String getOperation() {
        return operation;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }
}
