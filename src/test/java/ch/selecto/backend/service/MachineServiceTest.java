package ch.selecto.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import ch.selecto.backend.model.dao.Location;
import ch.selecto.backend.model.dao.Machine;
import ch.selecto.backend.model.dto.CreateMachineDto;
import ch.selecto.backend.repository.LocationRepository;
import ch.selecto.backend.repository.MachineRepository;
import ch.selecto.backend.repository.MachineStockRepository;

public class MachineServiceTest {

    private final LocationRepository mockLocationRepo = mock(LocationRepository.class);
    private final MachineRepository mockMachineRepo = mock(MachineRepository.class);
    private final MachineStockRepository mockMachineStockRepo = mock(MachineStockRepository.class);

    private MachineService machineService;
    private Location expLocation = Location.builder()
            .id(0)
            .street("Güterstrasse")
            .nr("190")
            .city("Basel")
            .zipCode(4053)
            .machines(List.of())
            .build();

    private Machine expMachine = Machine.builder()
            .id(0)
            .stock(List.of())
            .location(expLocation)
            .build();

    @Test
    void testCreate() {

        CreateMachineDto validDto = new CreateMachineDto(0);
        CreateMachineDto faultyDto = new CreateMachineDto(1);

        when(mockLocationRepo.findById(anyInt())).thenReturn(Optional.empty());
        when(mockLocationRepo.findById(0)).thenReturn(Optional.of(expLocation));

        when(mockMachineRepo.save(expMachine)).thenReturn(expMachine);

        machineService = new MachineService(mockLocationRepo, mockMachineRepo, null, null, null);

        assertEquals(expMachine, machineService.create(validDto));
        assertThrows(IllegalArgumentException.class, () -> machineService.create(faultyDto));

        verify(mockLocationRepo).findById(0);
        verify(mockLocationRepo).findById(1);
        verify(mockMachineRepo).save(expMachine);
    }

    @Test
    void testGetById() {
        when(mockMachineRepo.findById(anyInt())).thenReturn(Optional.empty());
        when(mockMachineRepo.findById(0)).thenReturn(Optional.of(expMachine));

        machineService = new MachineService(mockLocationRepo, mockMachineRepo, null, null, null);

        assertEquals(expMachine, machineService.getById(0));
        assertThrows(RuntimeException.class, () -> machineService.getById(1));

        verify(mockMachineRepo).findById(0);
        verify(mockMachineRepo).findById(1);
    }

    @Test
    void testBuyProduct() {

    }

    @Test
    void testReceiveOrder() {

    }
}
