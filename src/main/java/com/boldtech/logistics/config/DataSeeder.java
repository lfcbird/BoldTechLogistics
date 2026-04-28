package com.boldtech.logistics.config;

import com.boldtech.logistics.entity.*;
import com.boldtech.logistics.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedData(AppUserRepository users,
                               CustomerRepository customers,
                               DriverRepository drivers,
                               VehicleRepository vehicles,
                               TransportOrderRepository orders,
                               DispatchRepository dispatches,
                               BusinessDocumentRepository documents,
                               NotificationRepository notifications) {
        return args -> {
            if (users.count() == 0) {
                AppUser admin = new AppUser();
                admin.setName("Oyunbold Ganbold");
                admin.setEmail("admin@boldtech.local");
                admin.setPassword("admin123");
                admin.setRole(Role.ADMIN);
                users.save(admin);
            }

            if (customers.count() == 0) {
                Customer htl = new Customer();
                htl.setCompanyName("HTL Auto Transport Inc.");
                htl.setContactName("Operations Manager");
                htl.setPhone("(224) 678-8438");
                htl.setEmail("htlautotransport@htlauto.net");
                htl.setAddress("709 Kentshire Cir, Elgin, IL 60124");
                customers.save(htl);

                Customer hi5 = new Customer();
                hi5.setCompanyName("Hi5 Nails & Spa");
                hi5.setContactName("Business Owner");
                hi5.setPhone("(224) 433-6381");
                hi5.setEmail("hi5nails@yahoo.com");
                hi5.setAddress("271 Evergreen Dr, Vernon Hills, IL 60061");
                customers.save(hi5);

                Customer midwest = new Customer();
                midwest.setCompanyName("Midwest Carrier Group");
                midwest.setContactName("Dispatcher");
                midwest.setPhone("(312) 555-0102");
                midwest.setEmail("ops@midwestcarrier.example");
                midwest.setAddress("Chicago, IL");
                customers.save(midwest);
            }

            if (drivers.count() == 0) {
                Driver d1 = new Driver();
                d1.setName("John Driver");
                d1.setLicenseNo("D-1001");
                d1.setPhone("(312) 555-0101");
                drivers.save(d1);

                Driver d2 = new Driver();
                d2.setName("Alex Morgan");
                d2.setLicenseNo("D-1002");
                d2.setPhone("(847) 555-0102");
                drivers.save(d2);
            }

            if (vehicles.count() == 0) {
                Vehicle v1 = new Vehicle();
                v1.setPlateNo("IL-4097");
                v1.setType("Auto Transport");
                v1.setCapacity("Multi-car");
                vehicles.save(v1);

                Vehicle v2 = new Vehicle();
                v2.setPlateNo("IL-1562");
                v2.setType("Box Truck");
                v2.setCapacity("Medium");
                vehicles.save(v2);
            }

            if (orders.count() == 0) {
                Customer firstCustomer = customers.findAll().get(0);
                Driver firstDriver = drivers.findAll().get(0);
                Vehicle firstVehicle = vehicles.findAll().get(0);

                TransportOrder order = new TransportOrder();
                order.setCustomer(firstCustomer);
                order.setPickupAddress("Elgin, IL");
                order.setDeliveryAddress("Dallas, TX");
                order.setStatus(OrderStatus.ASSIGNED);
                orders.save(order);

                Dispatch dispatch = new Dispatch();
                dispatch.setOrder(order);
                dispatch.setDriver(firstDriver);
                dispatch.setVehicle(firstVehicle);
                dispatch.setStatus(DispatchStatus.SCHEDULED);
                dispatches.save(dispatch);

                BusinessDocument doc = new BusinessDocument();
                doc.setOrder(order);
                doc.setFileName("bill-of-lading-sample.pdf");
                doc.setDocumentType("Bill of Lading");
                doc.setStoragePath("/demo/bill-of-lading-sample.pdf");
                documents.save(doc);

                Notification notification = new Notification();
                notification.setOrder(order);
                notification.setChannel("EMAIL");
                notification.setMessage("Your delivery has been scheduled.");
                notification.setStatus(NotificationStatus.SENT);
                notifications.save(notification);
            }
        };
    }
}
