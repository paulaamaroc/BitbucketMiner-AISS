package aiss.bitbucketminer.model.raw.issue;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawIssueField {

    @JsonProperty("type")
    private String type;

    @JsonProperty("name")
    private String name;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "RawIssueField{" +
                "type='" + type + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
