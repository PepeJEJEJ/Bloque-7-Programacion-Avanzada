public class Arrai {
    public static void main(String[] args) {
        try {
            int[] nums = { 1, 2, 3 };
            System.out.println(nums[5]);
        } catch (NullPointerException | IndexOutOfBoundsException e) {
            System.out.println("Error: acceso inválido al array.");
        }
    }
}
