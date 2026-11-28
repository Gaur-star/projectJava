public class Array{ 
  public static void main(String[] args) {
    //    int[] num = new int[5];
    //    num[0] =10;
    //    num[1] =20;
    //    num[2] =30;
    //    num[3] =40;
    //    num[4] =50;
    //    System.out.println(num[3]);
    // }

    // in loop way 
    // for(int i=0;i<num.length;i++){
    //     num[i] = i;
    // }
    // String[] cars = {"Volvo", "suzuki", "BMw"};

    // calculate total sum
    int[] nums = {10, 20, 30, 40};
    int sum = 0;
    for(int i=0;i<nums.length;i++){
        sum = sum + nums[i];
    }
    System.out.println(sum);

  }
          

}