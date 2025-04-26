package aiss.bitbucketminer.model.miner;


import aiss.bitbucketminer.model.raw.comment.RawComment;
import aiss.bitbucketminer.model.raw.issue.RawIssue;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MinerComment {

    @JsonProperty("id")
    private String id;

    @JsonProperty("body")
    private String body;

    @JsonProperty("created_at")
    private String created_at;

    @JsonProperty("updated_at")
    private String updated_at;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name =  "user_id")
    private MinerUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name =  "issue_id")
    private MinerIssue issue;

    public MinerComment(RawComment rawComment) {
        this.id = String.valueOf(rawComment.getId());
        this.body = rawComment.getContent() != null ? rawComment.getContent().getRaw() : null;
        this.created_at = rawComment.getCreatedOn() != null ? rawComment.getCreatedOn() : null;
        this.updated_at = rawComment.getUpdatedOn() != null ? rawComment.getUpdatedOn() : null;
    }
    @JsonProperty("id")
    public String getId() {return id;}

    @JsonProperty("id")
    public void setId(String id) {this.id = id;}

    @JsonProperty("body")
    public String getBody() {return body;}

    @JsonProperty("body")
    public void setBody(String body) {this.body = body;}

    @JsonProperty("created_at")
    public String getCreated_at() {return created_at;}

    @JsonProperty("created_at")
    public void setCreated_at(String created_at) {this.created_at = created_at;}

    @JsonProperty("updated_at")
    public String getUpdated_at() {return updated_at;}

    @JsonProperty("updated_at")
    public void setUpdated_at(String updated_at) {this.updated_at = updated_at;}

    @JsonProperty("user")
    public MinerUser getUser() {return user;}

    @JsonProperty("user")
    public void setUser(MinerUser user) {this.user = user;}

    @JsonProperty("issue")
    public MinerIssue getIssue() {return issue;}

    @JsonProperty("issue")
    public void setIssue(MinerIssue issue) {this.issue = issue;}

    @Override
    public String toString() {
        return "MinerComment{" +
                "id='" + id + '\'' +
                ", body='" + body + '\'' +
                ", created_at='" + created_at + '\'' +
                ", updated_at='" + updated_at + '\'' +
                ", user=" + user +
                ", issue=" + issue +
                '}';
    }
}
