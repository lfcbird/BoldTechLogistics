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
                admin.setName("Demo Admin");
                admin.setEmail("admin@boldtech.local");
                admin.setPassword("admin123"); // Demo only. Replace with hashed password in production.
                admin.setRole(Role.ADMIN);
                users.save(admin);
            }

            if (customers.count() == 0) {
                Customer logisticsClient = new Customer();
                logisticsClient.setCompanyName("Demo Logistics Carrier");
                logisticsClient.setContactName("Operations Manager");
                logisticsClient.setPhone("(000) 000-0101");
                logisticsClient.setEmail("operations@demo-logistics.example");
                logisticsClient.setAddress("Sample Logistics Address, Illinois");
                customers.save(logisticsClient);

                Customer smallBusinessClient = new Customer();
                smallBusinessClient.setCompanyName("Demo Small Business Client");
                smallBusinessClient.setContactName("Business Owner");
                smallBusinessClient.setPhone("(000) 000-0102");
                smallBusinessClient.setEmail("owner@demo-smallbusiness.example");
                smallBusinessClient.setAddress("Sample Small Business Address, Illinois");
                customers.save(smallBusinessClient);

                Customer serviceBusinessClient = new Customer();
                serviceBusinessClient.setCompanyName("Sample Service Business");
                serviceBusinessClient.setContactName("Store Manager");
                serviceBusinessClient.setPhone("(000) 000-0103");
                serviceBusinessClient.setEmail("contact@sample-service.example");
                serviceBusinessClient.setAddress("Sample Service Business Address, Illinois");
                customers.save(serviceBusinessClient);
            }

            if (drivers.count() == 0) {
                Driver driverOne = new Driver();
                driverOne.setName("Demo Driver One");
                driverOne.setLicenseNo("D-DEMO-1001");
                driverOne.setPhone("(000) 000-0201");
                drivers.save(driverOne);

                Driver driverTwo = new Driver();
                driverTwo.setName("Demo Driver Two");
                driverTwo.setLicenseNo("D-DEMO-1002");
                driverTwo.setPhone("(000) 000-0202");
                drivers.save(driverTwo);
            }

            if (vehicles.count() == 0) {
                Vehicle vehicleOne = new Vehicle();
                vehicleOne.setPlateNo("DEMO-1001");
                vehicleOne.setType("Auto Transport");
                vehicleOne.setCapacity("Multi-car");
                vehicles.save(vehicleOne);

                Vehicle vehicleTwo = new Vehicle();
                vehicleTwo.setPlateNo("DEMO-1002");
                vehicleTwo.setType("Box Truck");
                vehicleTwo.setCapacity("Medium");
                vehicles.save(vehicleTwo);
            }

            if (orders.count() == 0) {
                Customer firstCustomer = customers.findAll().get(0);
                Customer secondCustomer = customers.findAll().get(1);
                Driver firstDriver = drivers.findAll().get(0);
                Driver secondDriver = drivers.findAll().get(1);
                Vehicle firstVehicle = vehicles.findAll().get(0);
                Vehicle secondVehicle = vehicles.findAll().get(1);

                TransportOrder orderOne = new TransportOrder();
                orderOne.setCustomer(firstCustomer);
                orderOne.setPickupAddress("Chicago, IL");
                orderOne.setDeliveryAddress("Dallas, TX");
                orderOne.setStatus(OrderStatus.ASSIGNED);
                orders.save(orderOne);

                TransportOrder orderTwo = new TransportOrder();
                orderTwo.setCustomer(secondCustomer);
                orderTwo.setPickupAddress("Vernon Hills, IL");
                orderTwo.setDeliveryAddress("Indianapolis, IN");
                orderTwo.setStatus(OrderStatus.CREATED);
                orders.save(orderTwo);

                Dispatch dispatchOne = new Dispatch();
                dispatchOne.setOrder(orderOne);
                dispatchOne.setDriver(firstDriver);
                dispatchOne.setVehicle(firstVehicle);
                dispatchOne.setStatus(DispatchStatus.SCHEDULED);
                dispatches.save(dispatchOne);

                Dispatch dispatchTwo = new Dispatch();
                dispatchTwo.setOrder(orderTwo);
                dispatchTwo.setDriver(secondDriver);
                dispatchTwo.setVehicle(secondVehicle);
                dispatchTwo.setStatus(DispatchStatus.SCHEDULED);
                dispatches.save(dispatchTwo);

                BusinessDocument documentOne = new BusinessDocument();
                documentOne.setOrder(orderOne);
                documentOne.setFileName("bill-of-lading-demo.pdf");
                documentOne.setDocumentType("Bill of Lading");
                documentOne.setStoragePath("/demo/bill-of-lading-demo.pdf");
                documents.save(documentOne);

                BusinessDocument documentTwo = new BusinessDocument();
                documentTwo.setOrder(orderOne);
                documentTwo.setFileName("proof-of-delivery-demo.pdf");
                documentTwo.setDocumentType("Proof of Delivery");
                documentTwo.setStoragePath("/demo/proof-of-delivery-demo.pdf");
                documents.save(documentTwo);

                Notification notificationOne = new Notification();
                notificationOne.setOrder(orderOne);
                notificationOne.setChannel("EMAIL");
                notificationOne.setMessage("Demo notification: the delivery has been scheduled.");
                notificationOne.setStatus(NotificationStatus.SENT);
                notifications.save(notificationOne);

                Notification notificationTwo = new Notification();
                notificationTwo.setOrder(orderTwo);
                notificationTwo.setChannel("SMS");
                notificationTwo.setMessage("Demo notification: a new order was created.");
                notificationTwo.setStatus(NotificationStatus.PENDING);
                notifications.save(notificationTwo);
            }
        };
    }
}
