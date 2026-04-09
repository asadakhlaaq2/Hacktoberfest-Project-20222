class Add2Numbers {

  public static void main(String[] args) {
    
    System.out.println("Enter two numbers");
    Scanner sc = new Scanner(System.in);
    int first = sc.nextInt();
    int second = sc.nextInt();
    
    System.out.println(first + " " + second);

    // add two numbers
    int ans= first + second;
    System.out.println("The sum is: " ans);
  }
}
