package com.tenco.srp.good;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

// ----------------------------
// 데이터 클래스들
@Getter
@RequiredArgsConstructor
class Order {
    private final String menuName;
}

@Getter
@RequiredArgsConstructor
class Coffee {
    private final String name;
}

// ----------------------------
// 역할 클래스들


/**
 * 역할 : 주문 담당
 */
class Kiosk {
    public Order takeOder (){
        System.out.println("손님,아메리카노 주문을 받았습니다.");
        return new Order("아메리카노");
    }

    public void processPayment(Order order) {
        System.out.println(order.getMenuName() + "주문 금액이 ??? 입니다.");
        System.out.println("영수증 출력");
    }
}

/**
 * 역할 : 커피 제조
 */
class Barista {
    public Coffee makeCoffee(Order order) {
        System.out.println(order.getMenuName() + "주문 확인");
        System.out.println("바리스타가 제조 .....");
        return new Coffee(order.getMenuName());
    }
}

/**
 * 역할 : 결제 처리
 */

public class CafeSimulation {

    public static void main(String[] args) {
        Kiosk kiosk = new Kiosk();
        Barista barista = new Barista();

        System.out.println("커피숍 영업 시작");

        Order order = kiosk.takeOder();

        System.out.println("------------");

        Coffee coffee = barista.makeCoffee(order);

        System.out.println("------------");

        kiosk.processPayment(order);

        System.out.println("손님 주문하신" + coffee.getName() + "이 나왔습니다.");

        System.out.println("영업 종료");
    }

}
