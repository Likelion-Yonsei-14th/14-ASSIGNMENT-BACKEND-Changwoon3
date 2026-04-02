public class Payment {
    // 결제 방식 (카드, 카카오페이 등)
    private String type;

    // 결제 금액
    private int amount;

    public Payment(String t, int a) {
        this.type = t;
        this.amount = a;
    }

    public boolean PaymentOk() {
        if (this.amount <= 0)
            return false;
        return true;
    }

    public void DoPayment() {
        if (this.type.equals("card")) {
            System.out.println("카드 결제: " + amount);
        } else if (this.type.equals("kakao")) {
            System.out.println("카카오페이 결제: " + amount);
        } else {
            System.out.println("지원하지 않는 결제 방식");
        }
    }
}
