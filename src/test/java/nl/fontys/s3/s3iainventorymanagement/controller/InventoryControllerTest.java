package nl.fontys.s3.s3iainventorymanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import nl.fontys.s3.s3iainventorymanagement.business.InventoryService;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.InventoryDto;
import nl.fontys.s3.s3iainventorymanagement.domain.Inventory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;


import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InventoryController.class)
@ExtendWith(SpringExtension.class)
class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InventoryService inventoryService;

    @Autowired
    private ObjectMapper objectMapper;

    private Inventory inventory1;
    private Inventory inventory2;
    private InventoryDto inventoryDto1;
    private InventoryDto inventoryDto2;

    @BeforeEach
    void setUp() {
        inventory1 = Inventory.builder()
                .id(1L)
                .productCode("P001")
                .quantity(100)
                .location("Warehouse A")
                .lastRestockedDate(LocalDate.parse("2024-10-24"))
                .build();

        inventory2 = Inventory.builder()
                .id(2L)
                .productCode("P001")
                .quantity(50)
                .location("Warehouse B")
                .lastRestockedDate(LocalDate.parse("2024-10-25"))
                .build();

        inventoryDto1 = InventoryDto.builder()
                .id(1L)
                .productCode("P001")
                .quantity(100)
                .location("Warehouse A")
                .lastRestockedDate(LocalDate.parse("2024-10-24"))
                .build();

        inventoryDto2 = InventoryDto.builder()
                .id(2L)
                .productCode("P001")
                .quantity(50)
                .location("Warehouse B")
                .lastRestockedDate(LocalDate.parse("2024-10-25"))
                .build();
    }

    @Test
    void getInventoriesByProductCode_shouldReturn200Response() throws Exception {
        // Arrange
        when(inventoryService.getInventoriesByProductCode("P001")).thenReturn(List.of(inventory1, inventory2));

        mockMvc.perform(get("/inventory/product/P001"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(List.of(inventoryDto1, inventoryDto2))));

        verify(inventoryService).getInventoriesByProductCode("P001");
    }

    @Test
    void addInventory_shouldReturn201Response() throws Exception {
        when(inventoryService.addInventory(any(Inventory.class))).thenReturn(inventory1);

        mockMvc.perform(post("/inventory")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inventoryDto1)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.productCode").value("P001"))
                .andExpect(jsonPath("$.quantity").value(100))
                .andExpect(jsonPath("$.location").value("Warehouse A"));

        verify(inventoryService).addInventory(any(Inventory.class));
    }

    @Test
    void updateInventory_shouldReturn200Response() throws Exception {
        when(inventoryService.updateInventory(any(Inventory.class))).thenReturn(inventory1);

        mockMvc.perform(put("/inventory/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inventoryDto1)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productCode").value("P001"))
                .andExpect(jsonPath("$.quantity").value(100))
                .andExpect(jsonPath("$.location").value("Warehouse A"));

        verify(inventoryService).updateInventory(any(Inventory.class));
    }

    @Test
    void deleteInventory_shouldReturn204Response() throws Exception {
        doNothing().when(inventoryService).deleteInventory(1L);

        mockMvc.perform(delete("/inventory/1"))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(inventoryService).deleteInventory(1L);
    }
}

