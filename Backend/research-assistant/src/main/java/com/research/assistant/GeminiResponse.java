package com.research.assistant;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
public class GeminiResponse {

    public List<Candidate> getCandidates() {
        return candidates;
    }

    public List<Candidate> candidates;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Candidate{

        public Content getContent() {
            return Content;
        }

        private Content Content;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Content{

        public List<Part> getParts() {
            return parts;
        }

        private List<Part> parts;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Part{

        public String getText() {
            return text;
        }

        private String text;
    }
}
