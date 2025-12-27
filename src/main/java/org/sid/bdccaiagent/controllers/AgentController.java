package org.sid.bdccaiagent.controllers;

import org.sid.bdccaiagent.agents.AIAgent;
import org.sid.bdccaiagent.rag.Documentindexor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

import java.awt.*;
import java.io.IOException;

@CrossOrigin("*")
@RestController
public class AgentController {
    private AIAgent agent;
    private Documentindexor indexor;

    public AgentController(AIAgent agent, Documentindexor indexor) {
        this.agent = agent;
        this.indexor = indexor;
    }

    @GetMapping(value = "/askAgent",produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> askAgent(@RequestParam(defaultValue = "Hello") String query) {
        return agent.onQuery(query);

    }

    @PostMapping(value = "/loadFile", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void loadFile(@RequestPart("file") MultipartFile file) throws IOException {
        indexor.loadFile(file);

    }
}
