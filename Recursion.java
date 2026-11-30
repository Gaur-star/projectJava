public class Recursion{
  public static void main(String[] args){
    int value = sum(5);
    System.out.println("the added value: ");
    System.out.println(value);
  }

  public static int sum(int k){
    if(k > 0){
      return k + sum(k-1);
    }else{
      return 0;
    }
  }
}




