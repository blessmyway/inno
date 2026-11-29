package chnu.edu.inno.controller;

import chnu.edu.inno.model.Item;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.javers.core.Changes;
import org.javers.core.Javers;
import org.javers.repository.jql.JqlQuery;
import org.javers.repository.jql.QueryBuilder;
import org.javers.shadow.Shadow;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/audit")
public class AuditController {

    private final Javers javers;

    @GetMapping(value = "/changes", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all changes for Item class")
    public ResponseEntity<String> getAllChanges() {
        JqlQuery jqlQuery = QueryBuilder.byClass(Item.class).build();
        Changes changes = javers.findChanges(jqlQuery);
        return ResponseEntity.ok(javers.getJsonConverter().toJson(changes));
    }

    @GetMapping(value = "/shadows", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get all shadows for Item class")
    public ResponseEntity<String> getAllShadows() {
        JqlQuery jqlQuery = QueryBuilder.byClass(Item.class).build();
        List<Shadow<Item>> shadows = javers.findShadows(jqlQuery);
        return ResponseEntity.ok(javers.getJsonConverter().toJson(shadows));
    }

    @GetMapping(value = "/changes/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get changes for a specific Item by ID")
    public ResponseEntity<String> getChangesById(@PathVariable String id) {
        JqlQuery jqlQuery = QueryBuilder.byInstanceId(id, Item.class).build();
        Changes changes = javers.findChanges(jqlQuery);
        return ResponseEntity.ok(javers.getJsonConverter().toJson(changes));
    }

    @GetMapping(value = "/shadows/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Get shadows (INITIAL, UPDATE, TERMINAL) for a specific Item by ID")
    public ResponseEntity<String> getShadowsById(@PathVariable String id) {
        JqlQuery jqlQuery = QueryBuilder.byInstanceId(id, Item.class).build();
        List<Shadow<Item>> shadows = javers.findShadows(jqlQuery);
        return ResponseEntity.ok(javers.getJsonConverter().toJson(shadows));
    }
}
