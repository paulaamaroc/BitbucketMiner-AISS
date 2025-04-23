package aiss.bitbucketminer.controller;

import aiss.bitbucketminer.exception.ProjectNotFoundException;
import aiss.bitbucketminer.model.miner.MinerProject;
import aiss.bitbucketminer.model.raw.commit.RawCommit;
import aiss.bitbucketminer.model.raw.project.RawProject;
import aiss.bitbucketminer.service.CommitService;
import aiss.bitbucketminer.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
            @PathVariable String repo_slug,
            @RequestParam(name = "nCommits", required = false, defaultValue = "5") String nCommits,
            @RequestParam(name = "nIssues", required = false, defaultValue = "5") String nIssues,
            @RequestParam(name = "maxPages", required = false, defaultValue = "2") String maxPages
    ) throws ProjectNotFoundException {
        RawProject rawProject = this.projectService.getRawProject(workspace, repo_slug);

        if (rawProject == null) {
            throw new ProjectNotFoundException();
        }

        List<RawCommit> rawCommits = this.commitService.getRawCommits(workspace, repo_slug, nCommits, maxPages);
        return new MinerProject(rawProject, rawCommits);
    }

}
