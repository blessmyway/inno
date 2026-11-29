package chnu.edu.inno.controller;

import chnu.edu.inno.model.Item;
import chnu.edu.inno.model.dto.response.ApiResponse;
import chnu.edu.inno.model.dto.response.BaseMetaData;
import chnu.edu.inno.model.dto.response.PaginationMetaData;
import chnu.edu.inno.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.StringToClassMapItem;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1/items")
public class ItemController {

    private final ItemService itemService;

    @GetMapping("/{id}")
    @Operation(summary = "Get item by ID", description = "Returns a single item wrapped in ApiResponse")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Item found"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Item not found")
    })
    public ResponseEntity<ApiResponse<BaseMetaData, Item>> getItemById(@PathVariable String id) {
        ApiResponse<BaseMetaData, Item> response = itemService.getItemById(id);
        HttpStatus status = response.getMeta().isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    @Operation(summary = "Get all items", description = "Returns a list of all items wrapped in ApiResponse")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Items retrieved successfully")
    })
    public ResponseEntity<ApiResponse<BaseMetaData, List<Item>>> getAllItems() {
        ApiResponse<BaseMetaData, List<Item>> response = itemService.getAllItems();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @Operation(summary = "Create a new item", description = "Creates a new item and returns it wrapped in ApiResponse")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Item created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<ApiResponse<BaseMetaData, Item>> createItem(@RequestBody Item item) {
        ApiResponse<BaseMetaData, Item> response = itemService.createItem(item);
        HttpStatus status = response.getMeta().isSuccess() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST;
        return new ResponseEntity<>(response, status);
    }

    @PutMapping
    @Operation(summary = "Update an existing item", description = "Updates an existing item by its ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Item updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Item not found")
    })
    public ResponseEntity<ApiResponse<BaseMetaData, Item>> updateItem(@RequestBody Item item) {
        ApiResponse<BaseMetaData, Item> response = itemService.updateItem(item);
        HttpStatus status = response.getMeta().isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
        return new ResponseEntity<>(response, status);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an item", description = "Deletes an item by ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Item deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Item not found")
    })
    public ResponseEntity<ApiResponse<BaseMetaData, Void>> deleteItem(@PathVariable String id) {
        ApiResponse<BaseMetaData, Void> response = itemService.deleteItemById(id);
        HttpStatus status = response.getMeta().isSuccess() ? HttpStatus.OK : HttpStatus.NOT_FOUND;
        return new ResponseEntity<>(response, status);
    }

    @GetMapping("/page")
    @Operation(
            method = "GET",
            summary = "Get ALL items, ASC, PAGEABLE. Default 5 items per page",
            description = "Fetch a PAGE of items by page number and size"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Success. Return page of items",
                    content = {
                            @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(
                                            type = "object",
                                            properties = {
                                                    @StringToClassMapItem(key = "meta", value = PaginationMetaData.class),
                                                    @StringToClassMapItem(key = "data", value = Item.class)
                                            }
                                    )
                            )
                    }
            )
    })
    public ResponseEntity<ApiResponse<PaginationMetaData, Item>> getItemsPage(
            @Parameter(description = "Request parameter. Page of paginated result. Cannot be less than zero")
            @RequestParam(name = "page", defaultValue = "0", required = false) Integer page,
            @Parameter(description = "Request parameter. Size of paginated page result. Cannot be less than zero")
            @RequestParam(name = "size", defaultValue = "5", required = false) Integer size
    ) {
        return ResponseEntity.ok(itemService.getPage(page, size));
    }
}
