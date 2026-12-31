// package Enums;

// public class Order {

//     void main() {
//         OrderStatus order1 = OrderStatus.CANCELLED;
//         System.out.println(order1);
//         // System.out.println(order1 == OrderStatus.PAID);//true will be paid
//         // if (order1 == OrderStatus.PAID) {
//         //     System.out.println("Ready to ship");
//         // } else if (order1 == OrderStatus.CANCELLED) {
//         //     System.out.println("Order have been cancelled");
//         // } else if (order1 == order1.REFUNDED) {
//         //     System.out.println("Refunded amount to user");
//         // }
//         System.out.println(order1.name());
//         System.out.println(order1.ordinal());
//         for (OrderStatus o : OrderStatus.values()) {
//             System.out.println(o);
//         }
//         try {
//             OrderStatus x = OrderStatus.valueOf("refunded");

//         } catch (Exception e) {
//             System.out.println("Unknown status");
//         }

//     }

// }

// enum OrderStatus {
//     CREATED, PAID, SHIPPED, DELIVERED, CANCELLED, REFUNDED
// }
