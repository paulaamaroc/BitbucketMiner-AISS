package aiss.bitbucketminer;

import aiss.bitbucketminer.model.raw.commit.RawCommit;
import aiss.bitbucketminer.model.raw.project.RawProject;
import aiss.bitbucketminer.service.CommitService;
import aiss.bitbucketminer.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class BitbucketminerApplicationTests {

	private final String workspace = "gentlero";
	private final String repo_slug = "bitbucket-api";

	@Autowired
	ProjectService projectService;

	@Autowired
	CommitService commitService;

	@Test
	void getRawProjectTest() {
		RawProject rawProject = projectService.getRawProject(workspace, repo_slug);
		System.out.println(rawProject);
		assertNotNull(rawProject);
	}

	@Test
	void getRawCommitsTest() {
		List<RawCommit> rawCommits = commitService.getRawCommits(workspace, repo_slug);
		System.out.println(rawCommits);
		assertNotNull(rawCommits);
	}

}
