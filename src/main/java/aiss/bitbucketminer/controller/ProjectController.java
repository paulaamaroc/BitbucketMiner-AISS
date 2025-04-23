package aiss.bitbucketminer.controller;

import aiss.bitbucketminer.model.miner.MinerProject;
import aiss.bitbucketminer.model.raw.commit.RawCommit;
import aiss.bitbucketminer.model.raw.project.RawProject;
import aiss.bitbucketminer.service.CommitService;
import aiss.bitbucketminer.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bitbucket")
public class ProjectController {

    @Autowired
    ProjectService projectService;

    @Autowired
    CommitService commitService;

    @GetMapping("/{workspace}/{repo_slug}")
    public MinerProject findOne(
            @PathVariable String workspace,
            @PathVariable String repo_slug
    ) {
        RawProject rawProject = this.projectService.getRawProject(workspace, repo_slug);
        List<RawCommit> rawCommits = this.commitService.getRawCommits(workspace, repo_slug);
        return new MinerProject(rawProject, rawCommits);
    }

}
