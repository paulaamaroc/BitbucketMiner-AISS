package aiss.bitbucketminer.model.raw.comment;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawCommentIssue {

    @JsonProperty("type")
    private String type;

    // Getters & Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "RawCommentIssue{" +
                "type='" + type + '\'' +
                '}';
    }
}
