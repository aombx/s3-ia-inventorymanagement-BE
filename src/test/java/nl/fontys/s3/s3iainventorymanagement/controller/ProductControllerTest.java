package nl.fontys.s3.s3iainventorymanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import nl.fontys.s3.s3iainventorymanagement.business.ProductService;
import nl.fontys.s3.s3iainventorymanagement.controller.dtos.ProductDto;
import nl.fontys.s3.s3iainventorymanagement.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;


@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    private ProductDto productDto;
    private Product product;

    @BeforeEach
    void setUp() {
        product = Product.builder()
                .id(1L)
                .code("P001")
                .name("Test Product")
                .price(100.0)
                .build();

        productDto = ProductDto.builder()
                .id(1L)
                .code("P001")
                .name("Test Product")
                .price(100.0)
                .build();
    }

    @Test
    @WithMockUser(username = "admin", roles = {"PRODUCT_MANAGER"}) // Simulate a user with a valid role
    void getProducts_shouldReturn200ResponseWithProductArray() throws Exception {
        List<Product> products = List.of(product);
        List<ProductDto> productDtos = List.of(productDto);

        when(productService.getProducts()).thenReturn(products);

        mockMvc.perform(get("/products"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(productDtos)));

        verify(productService).getProducts();
    }

    @Test
    @WithMockUser(username = "admin", roles = {"PRODUCT_MANAGER"})
    void getProduct_shouldReturn200ResponseWithProduct() throws Exception {
        when(productService.getProduct("P001")).thenReturn(product);

        mockMvc.perform(get("/products/P001"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("P001"))
                .andExpect(jsonPath("$.name").value("Test Product"));

        verify(productService).getProduct("P001");
    }

    @Test
    @WithMockUser(username = "admin", roles = {"PRODUCT_MANAGER"})
    void createProduct_shouldReturn201Response() throws Exception {
        when(productService.createProduct(any(Product.class))).thenReturn(product);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productDto)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("P001"))
                .andExpect(jsonPath("$.name").value("Test Product"));

        verify(productService).createProduct(any(Product.class));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"PRODUCT_MANAGER"})
    void updateProduct_shouldReturn200Response() throws Exception {
        when(productService.updateProduct(any(Product.class))).thenReturn(product);

        mockMvc.perform(put("/products/P001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(productDto)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("P001"))
                .andExpect(jsonPath("$.name").value("Test Product"));

        verify(productService).updateProduct(any(Product.class));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"PRODUCT_MANAGER"})
    void deleteProduct_shouldReturn204Response() throws Exception {
        doNothing().when(productService).deleteProduct("P001");

        mockMvc.perform(delete("/products/P001"))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(productService).deleteProduct("P001");
    }
}
