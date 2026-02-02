package SlowAndFastPointer;

public class SlowAndFast {


    public static void main(String[] args) {
//        findDuplicate

        System.out.println("isHappy(19) : "+ isHappy(19));
        System.out.println("isHappy(5) : "+ isHappy(5));
    }

    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];

        while(true){
            slow = nums[slow];

            fast = nums[fast];
            fast = nums[fast];

            if(slow == fast){
                slow = nums[0];
                while(slow != fast){
                    slow = nums[slow];
                    fast = nums[fast];
                }
                return slow;
            }

        }

    }


    public static boolean isHappy(int n) {
        int slow = n ;
        int fast = n ;
        while(fast != 1){
            slow = doSqureOfDigit(slow);
            fast = doSqureOfDigit(doSqureOfDigit(fast));

            if(slow == fast && fast !=1 ){
                return false;
            }
        }
        return true;

    }

    public static int doSqureOfDigit(int number){
        int square = 0;
        while(number > 0){
            int d = number%10;
            square = square + d * d;
            number = number /10;
        }
        return square;

    }
}
