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

    private Inventory inventory;
    private InventoryDto inventoryDto;

    @BeforeEach
    void setUp() {
        inventory = Inventory.builder()
                .id(1L)
                .productCode("P001")
                .quantity(100)
                .location("Warehouse A")
                .lastRestockedDate(LocalDate.parse("2024-10-24"))
                .build();

        inventoryDto = InventoryDto.builder()
                .id(1L)
                .productCode("P001")
                .quantity(100)
                .location("Warehouse A")
                .lastRestockedDate(LocalDate.parse("2024-10-24"))
                .build();
    }

    @Test
    void getInventoryByProductCode_shouldReturn200Response() throws Exception {
        when(inventoryService.getInventoryByProductCode("P001")).thenReturn(inventory);

        mockMvc.perform(get("/inventory/P001"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(inventoryDto)));

        verify(inventoryService).getInventoryByProductCode("P001");
    }



    @Test
    void addInventory_shouldReturn201Response() throws Exception {
        when(inventoryService.addInventory(any(Inventory.class))).thenReturn(inventory);

        mockMvc.perform(post("/inventory")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inventoryDto)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.productCode").value("P001"))
                .andExpect(jsonPath("$.quantity").value(100))
                .andExpect(jsonPath("$.location").value("Warehouse A"));

        verify(inventoryService).addInventory(any(Inventory.class));
    }

    @Test
    void updateInventory_shouldReturn200Response() throws Exception {
        when(inventoryService.updateInventory(any(Inventory.class))).thenReturn(inventory);

        mockMvc.perform(put("/inventory/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inventoryDto)))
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
