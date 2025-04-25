package aiss.bitbucketminer.model.raw.issue;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonIgnoreProperties(ignoreUnknown = true)
public class RawIssue {

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("title")
    private String title;

    @JsonProperty("state")
    private String state;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("priority")
    private String priority;

    @JsonProperty("created_on")
    private String created_on;

    @JsonProperty("updated_on")
    private String updated_on;

    @JsonProperty("edited_on")
    private String edited_on;

    @JsonProperty("votes")
    private Integer votes;

    @JsonProperty("repository")
    private RawIssueField repository;

    @JsonProperty("reporter")
    private RawIssueField reporter;

    @JsonProperty("assignee")
    private RawIssueField assignee;

    @JsonProperty("milestone")
    private RawIssueField milestone;

    @JsonProperty("version")
    private Integer version;

    @JsonProperty("component")
    private RawIssueField component;

    @JsonProperty("content")
    private RawIssueContent content;

    // Getters and setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getCreated_on() {
        return created_on;
    }

    public void setCreated_on(String created_on) {
        this.created_on = created_on;
    }

    public String getUpdated_on() {
        return updated_on;
    }

    public void setUpdated_on(String updated_on) {
        this.updated_on = updated_on;
    }

    public String getEdited_on() {
        return edited_on;
    }

    public void setEdited_on(String edited_on) {
        this.edited_on = edited_on;
    }

    public Integer getVotes() {
        return votes;
    }

    public void setVotes(Integer votes) {
        this.votes = votes;
    }

    public RawIssueField getRepository() {
        return repository;
    }

    public void setRepository(RawIssueField repository) {
        this.repository = repository;
    }

    public RawIssueField getReporter() {
        return reporter;
    }

    public void setReporter(RawIssueField reporter) {
        this.reporter = reporter;
    }

    public RawIssueField getAssignee() {
        return assignee;
    }

    public void setAssignee(RawIssueField assignee) {
        this.assignee = assignee;
    }

    public RawIssueField getMilestone() {
        return milestone;
    }

    public void setMilestone(RawIssueField milestone) {
        this.milestone = milestone;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public RawIssueField getComponent() {
        return component;
    }

    public void setComponent(RawIssueField component) {
        this.component = component;
    }

    public RawIssueContent getContent() {
        return content;
    }

    public void setContent(RawIssueContent content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "RawIssue{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", state='" + state + '\'' +
                ", kind='" + kind + '\'' +
                ", priority='" + priority + '\'' +
                ", created_on='" + created_on + '\'' +
                ", updated_on='" + updated_on + '\'' +
                ", edited_on='" + edited_on + '\'' +
                ", votes=" + votes +
                ", repository=" + repository +
                ", reporter=" + reporter +
                ", assignee=" + assignee +
                ", milestone=" + milestone +
                ", version=" + version +
                ", component=" + component +
                ", content=" + content +
                '}';
    }
}
