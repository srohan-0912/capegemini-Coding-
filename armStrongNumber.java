 class armStrongNumber {
    public static void main(String[] args) {
     int num = 153;
        int num1 = num;
        int temp = num;
        int cnt = 0;
        while(temp > 0){
            temp /= 10;
            cnt++;
        }
        int sum = 0;
        temp = num;
        while(temp > 0){
            int rem = temp % 10;
            int prod = 1;
            int pow=cnt;
           while(pow>0){
            prod *= rem;
            pow--;
           }
            sum += prod;
            temp /= 10;
        }

        if(sum == num1){
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }

    }
}