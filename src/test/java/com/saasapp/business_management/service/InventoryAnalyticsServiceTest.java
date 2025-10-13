package com.saasapp.business_management.service;

import com.saasapp.business_management.entity.Business;
import com.saasapp.business_management.entity.InventoryItem;
import com.saasapp.business_management.repository.InventoryItemRepository;
import org.junit.jupiter.api.*;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.mockito.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryAnalyticsServiceTest {
//    private static final Logger logger = LoggerFactory.getLogger(BusinessService.class);

    @Mock
    private InventoryItemRepository repository;

    @InjectMocks
    private InventoryAnalyticsService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void testCalculateTotalStockValue() {
        List<InventoryItem> items = List.of(
                new InventoryItem(1L, "ItemA", "SKU1", 10, 100.0, 5, null),
                new InventoryItem(2L, "ItemB", "SKU2", 5, 50.0, 2, null)
        );

        when(repository.findByBusinessId(1L)).thenReturn(items);

        double total = service.calculateTotalStockValue(1L);
        assertEquals(1250.0, total);
    }

    @Test
    void testGetLowStockItems() {
        Business business = new Business();
        business.setId(1L);

        InventoryItem lowStock = new InventoryItem(1L, "Pen", "PEN01", 3, 10.0, 5, business);
        InventoryItem sufficient = new InventoryItem(2L, "Book", "BK01", 20, 100.0, 5, business);

        when(repository.findByBusinessId(1L)).thenReturn(List.of(lowStock, sufficient));

        var result = service.getLowStockItems(1L);

        assertEquals(1, result.size());
        assertEquals("Pen", result.get(0).getItemName());
    }

}
