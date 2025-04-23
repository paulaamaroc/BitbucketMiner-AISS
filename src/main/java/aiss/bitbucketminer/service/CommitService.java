package aiss.bitbucketminer.service;

import aiss.bitbucketminer.model.raw.commit.RawCommit;
import aiss.bitbucketminer.model.raw.commit.RawCommitWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class CommitService {

    @Value("${bitbucketminer.base}")
    private String base;

    @Autowired
    RestTemplate template;

    public List<RawCommit> getRawCommits(String workspace, String repo_slug) {
        try {
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<RawCommitWrapper> entity = new HttpEntity<>(null, headers);

            ResponseEntity<RawCommitWrapper> response = this.template.exchange(
                    this.base + "/" + workspace + "/" + repo_slug + "/commits",
                    HttpMethod.GET,
                    entity,
                    RawCommitWrapper.class
            );

            return response.getBody().getValues();
        } catch (RestClientResponseException e) {
            return List.of();
        }
    }

}
