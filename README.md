# 📌 3주차 객체지향 & DI 과제

## 1️⃣ 문제 상황 분석


    1) 구조의 문제점
        서비스 내부 EmailSender라는 직접적 구현체에 서비스 의존
        -> 서비스는 서비스 기능만 해야하는데 너무 많은 권한 부여
        -> 이메일 api등 변경사항이 발생하였을 때 서비스 코드를 다 고쳐야할 수 있음 (변경에 취약)
    2) 기능 추가시 발생 가능한 문제
        매 기능을 새로 서비스에 구현해야함
        -> 코드 확장성 부족/복잡도 증가
---

## 2️⃣ 인터페이스 도입 이유

    1) 알림 기능에 인터페이스 도입시 좋은점
        서비스와 알림 기능을 분리해 서비스는 사용자와의 상호작용만 신경쓰고 알림의 내부 메커니즘은 신경쓰지 않아도 됨
    2) 여전히 남는 문제
        여전히 서비스 측에서 구현체를 선택해야 하기에 완벽하게 기능이 분리되지는 않음

---

## 3️⃣ DIP & DI

    1) DIP를 적용한다는 것은?
        고수준 모듈이 저수준 모듈의 구현에 의존하지 않고 모두 추상화한 개념에 의존하도록 하는 것
        즉, 예시 기준으로 EmailSender라는 매우 구체적인 구현에 서비스가 의존하는게 아니라, NotificationSender라는 좀 더 추상적인 구현에 의존하도록 하는 것.
    2) DI란?
        어떤 클래스 A인 객체가 있고 그 객체가 다른 클래스 B인 객체를 사용한다고 하자.이때 클래스 A내에서 직접 구현하는게 아니라, 클래스A인 객체를 사용하는 코드가 어떤 클래스의 객체를 사용할지 선택권을 주는 방식이다.
        
    3) 객체를 직접 생성하는 방식 vs DI방식의 차이?
        클래스 내부에서 구현을 직접적으로 하냐 안 하냐가 다르다
        직접 구현한다면
            this.sender = new SmsSender();이런 형태로 클래스 내부에서 구현하지만
        DI방식을 사용하면
        class Service(Sender sender)
            this.sender = sender;
        
        Service s(new SmsSender());
        이런식으로 사용한다.

---

## 4️⃣ 수동 DI 설계
    1) 필요한 클래스와 역할
    NotifcationSender : 인터페이스
        이 안에서 세부구현된 SmsSender() 등..
    NotifiactionService: 유저와 상호작용할 클래스
    Appconfig : 실제 조립하는 역할

    정리하면 NotificationSender에서 알림은 알림대로 구현하고
    서비스는 서비스대로 구현하고
    서로가 서로를 쓰고 해야될대 Appconfig가 서로를 합쳐주는 것이다.

    2) 객체 생성과 의존성 연결은 Appconfig에서 이루어진다
    main함수에서 만들어진 객체를 사용할때는 다음처럼 Appconfig만을 사용하면 된다!
    AppConfig config = new AppConfig();

    NotificationService service = config.notificationService();

    service.notify(...);

---

## 5️⃣ Spring DI
    1) 수동 DI의 한계
        결국 클래스와 객체의 종류가 많아지면 Appconfig의 복잡도가 매우 높아질 수 있다. 
    2) Spring은 DI를 자동으로 해준다.
    3) 
        @Configuration: Appconfig 지정
        @Bean: 객체 만드는 메서드 지정
        @ComponentScan: 패키지에서 @Component로 지정된 클래스 스캔해서 등록한다.

---

## 6️⃣ 느낀 점
    결국 커다란 코드를 관리하기 위해서 다른쪽의 구체적 구현이 미치는 영향을 줄이고자 하는 노력이 느껴졌다. 
    각자 할일만 잘하자고 분업을 하는 느낌?