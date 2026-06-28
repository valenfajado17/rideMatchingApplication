package com.ecabs.ridemaching.service;

import com.ecabs.ridemaching.dto.Dtos.*;
import com.ecabs.ridemaching.exception.DriverNotFoundException;
import com.ecabs.ridemaching.model.Driver;
import com.ecabs.ridemaching.model.Location;
import com.ecabs.ridemaching.repository.DriverRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class DriverServiceTest {

    public DriverService driverService;
    public DriverRepository driverRepository;

    @BeforeEach
    void setUp(){
        driverRepository = new DriverRepository();
        driverService = new DriverService(driverRepository);
    }

    @Test
    void shouldRegisterNeDriver() {
        DriverRequest request = new DriverRequest("D1", "Luke",  new LocationDto(-6.2, 5.8));
        DriverResponse response = driverService.registerOrUpdateDriver(request);

        assertThat(response.driverId()).isEqualTo("D1");
        assertThat(response.name()).isEqualTo("Luke");
        assertThat(response.isAvailable()).isTrue();
        assertThat(response.location().x()).isEqualTo(-6.2);
        assertThat(response.location().y()).isEqualTo(5.8);
    }

    @Test
    void shouldUpdateDriverLocation(){
        DriverRequest initial = new DriverRequest("D1", "Cris", new LocationDto(0.0, 0.0));
        driverService.registerOrUpdateDriver(initial);

        DriverRequest updated = new DriverRequest("D1", "Cris", new LocationDto(5.0, 5.0));
        DriverResponse response = driverService.registerOrUpdateDriver(updated);

        assertThat(response.location().x()).isEqualTo(5.0);
        assertThat(response.location().y()).isEqualTo(5.0);
    }

    @Test
    void shouldGetDriverById() {
        driverService.registerOrUpdateDriver(new DriverRequest("D1", "Luke", new LocationDto(0.0, 0.0 )));

        assertThat(driverService.getDriverById("D1").getName()).isEqualTo("Luke");
    }

    @Test
    void shouldReturnDriversOrderedByDistance() {
        driverService.registerOrUpdateDriver(new DriverRequest("D1", "Cris", new LocationDto(0.0, 0.0)));
        driverService.registerOrUpdateDriver(new DriverRequest("D2","John",new LocationDto(10.0,10.0)));

        var drivers = driverService.getNearestDriversAvailable(new Location(1.0, 1.0));

        assertThat(drivers.get(0).driverId()).isEqualTo("D1");
        assertThat(drivers.get(1).driverId()).isEqualTo("D2");
    }

    @Test
    void shouldThrowWhenDriverDoesNotExist() {
         assertThatThrownBy(() -> driverService.getDriverById("UNKNOWN"))
                .isInstanceOf(DriverNotFoundException.class);
    }

    @Test
    void shouldUpdateExistingDriverInsteadOfCreatingDuplicate() {
        driverService.registerOrUpdateDriver(new DriverRequest("D1", "Cris", new LocationDto(0.0, 0.0)));
        driverService.registerOrUpdateDriver(new DriverRequest("D1","Christopher",new LocationDto(10.0,10.0)));

        Driver driver = driverService.getDriverById("D1");
        assertThat(driver.getName()).isEqualTo("Christopher");
    }
}
