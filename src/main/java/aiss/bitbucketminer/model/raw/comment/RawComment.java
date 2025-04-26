package aiss.bitbucketminer.model.raw.comment;

import aiss.bitbucketminer.model.raw.issue.RawIssue;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import aiss.bitbucketminer.model.raw.user.RawUser;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawComment {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("created_on")
    private String createdOn;

    @JsonProperty("updated_on")
    private String updatedOn;

    @JsonProperty("content")
    private RawCommentContent content;

    @JsonProperty("user")
    private RawUser user;

    @JsonProperty("issue")
    private RawIssue issue;


    // Getters & Setters

    @JsonProperty("id")
    public Integer getId() {return id;}

    @JsonProperty("id")
    public void setId(Integer id) {this.id = id;}

    @JsonProperty("created_at")
    public String getCreatedOn() {return createdOn;}

    @JsonProperty("created_at")
    public void setCreatedOn(String createdOn) {this.createdOn = createdOn;}

    @JsonProperty("updated_at")
    public String getUpdatedOn() {return updatedOn;}

    @JsonProperty("updated_at")
    public void setUpdatedOn(String updatedOn) {this.updatedOn = updatedOn;}

    @JsonProperty("content")
    public RawCommentContent getContent() {return content;}

    @JsonProperty("content")
    public void setContent(RawCommentContent content) {this.content = content;}

    @JsonProperty("user")
    public RawUser getUser() {return user;}

    @JsonProperty("user")
    public void setUser(RawUser user) {this.user = user;}

    @JsonProperty("issue")
    public RawIssue getIssue() {return issue;}

    @JsonProperty("issue")
    public void setIssue(RawIssue issue) {this.issue = issue;}

    @Override
    public String toString() {
        return "RawComment{" +
                "id=" + id +
                ", createdOn='" + createdOn + '\'' +
                ", updatedOn='" + updatedOn + '\'' +
                ", content=" + content +
                ", user=" + user +
                ", issue=" + issue +
                '}';
    }
}
