package operators.logic;

public class ShoppingEligibilitySystem {
    public static void main (String[] args) {

        int age = 17;
        int totalShoppingAmount = 25;
        boolean isPremiumMember = true;
        boolean hasDiscountVoucher = true;
        boolean isAccountBlocked = true;

        boolean isEligibleForFreeDelivery = totalShoppingAmount >= 50 || isPremiumMember;
        boolean isEligibleForDiscount = totalShoppingAmount >= 30 && hasDiscountVoucher;
        boolean isEligibleForReward = isPremiumMember && totalShoppingAmount >= 100;
        boolean hasActiveAccount = !isAccountBlocked;
        boolean canPlaceOrder = age >= 18 && hasActiveAccount;

        System.out.println("Free delivery: " + isEligibleForFreeDelivery);
        System.out.println("Discount eligible: " + isEligibleForDiscount);
        System.out.println("Can place order: " + canPlaceOrder);
        System.out.println("Exclusive reward: " + isEligibleForReward);
        System.out.println("Active account: " + hasActiveAccount);
    }
}
