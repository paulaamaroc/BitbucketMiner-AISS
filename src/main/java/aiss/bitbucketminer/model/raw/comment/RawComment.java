package aiss.bitbucketminer.model.raw.comment;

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

    @JsonProperty("deleted")
    private Boolean deleted;

    @JsonProperty("inline")
    private RawCommentInline inline;

    @JsonProperty("links")
    private Map<String, RawCommentLink> links;

    @JsonProperty("issue")
    private RawCommentIssue issue;

    // Getters & Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(String createdOn) {
        this.createdOn = createdOn;
    }

    public String getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(String updatedOn) {
        this.updatedOn = updatedOn;
    }

    public RawCommentContent getContent() {
        return content;
    }

    public void setContent(RawCommentContent content) {
        this.content = content;
    }

    public RawUser getUser() {
        return user;
    }

    public void setUser(RawUser user) {
        this.user = user;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public RawCommentInline getInline() {
        return inline;
    }

    public void setInline(RawCommentInline inline) {
        this.inline = inline;
    }

    public Map<String, RawCommentLink> getLinks() {
        return links;
    }

    public void setLinks(Map<String, RawCommentLink> links) {
        this.links = links;
    }

    public RawCommentIssue getIssue() {
        return issue;
    }

    public void setIssue(RawCommentIssue issue) {
        this.issue = issue;
    }

    @Override
    public String toString() {
        return "RawComment{" +
                "id=" + id +
                ", createdOn='" + createdOn + '\'' +
                ", updatedOn='" + updatedOn + '\'' +
                ", content=" + content +
                ", user=" + user +
                ", deleted=" + deleted +
                ", inline=" + inline +
                ", links=" + links +
                ", issue=" + issue +
                '}';
    }
}
