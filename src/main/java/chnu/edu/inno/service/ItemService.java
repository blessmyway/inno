package chnu.edu.inno.service;

import chnu.edu.inno.model.Item;
import chnu.edu.inno.model.dto.response.ApiResponse;
import chnu.edu.inno.model.dto.response.BaseMetaData;
import chnu.edu.inno.model.dto.response.PaginationMetaData;
import chnu.edu.inno.repository.ItemRepository;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    @PostConstruct
    public void init() {
        itemRepository.deleteAll();
        List<Item> items = List.of(
                new Item("Milk", "000001", 1),
                new Item("Bread", "00002", 2),
                new Item("Sugar", "00003", 3),
                new Item("Salt", "00004", 1),
                new Item("Meat", "00005", 1),
                new Item("Chips", "00006", 3),
                new Item("Coca-Cola", "00007", 1),
                new Item("Hot dog", "00008", 1)
        );
        itemRepository.saveAll(items);
    }

    public ApiResponse<BaseMetaData, List<Item>> getAllItems() {
        List<Item> items = itemRepository.findAll();
        return new ApiResponse<>(new BaseMetaData(200, true), items);
    }

    public ApiResponse<BaseMetaData, Item> getItemById(String id) {
        Item item = itemRepository.findById(id).orElse(null);
        if (item == null) {
            return new ApiResponse<>(new BaseMetaData(404, false, "Item not found"), null);
        }
        return new ApiResponse<>(new BaseMetaData(200, true), item);
    }

    public ApiResponse<BaseMetaData, Item> createItem(Item item) {
        if (item == null || item.getName() == null || item.getName().isBlank()) {
            return new ApiResponse<>(new BaseMetaData(400, false, "Invalid item data"), null);
        }
        Item saved = itemRepository.save(item);
        return new ApiResponse<>(new BaseMetaData(201, true), saved);
    }

    public ApiResponse<BaseMetaData, Item> updateItem(Item item) {
        if (item == null || item.getId() == null || !itemRepository.existsById(item.getId())) {
            return new ApiResponse<>(new BaseMetaData(404, false, "Item not found for update"), null);
        }
        Item updated = itemRepository.save(item);
        return new ApiResponse<>(new BaseMetaData(200, true), updated);
    }

    public ApiResponse<BaseMetaData, Void> deleteItemById(String id) {
        Item item = itemRepository.findById(id).orElse(null);
        if (item == null) {
            return new ApiResponse<>(new BaseMetaData(404, false, "Item not found for deletion"), null);
        }
        itemRepository.delete(item);
        return new ApiResponse<>(new BaseMetaData(200, true), null);
    }

    public ApiResponse<PaginationMetaData, Item> getPage(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        Page<Item> items = itemRepository.findAll(pageable);

        PaginationMetaData metaData = new PaginationMetaData();
        metaData.setNumber(items.getNumber());
        metaData.setSize(items.getSize());
        metaData.setTotalElements(items.getTotalElements());
        metaData.setTotalPages(items.getTotalPages());
        metaData.setFirst(items.isFirst());
        metaData.setLast(items.isLast());

        List<Item> list = items.getContent();
        return new ApiResponse<>(metaData, list);
    }
}
