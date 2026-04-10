package part1_control_flow_loops;

public class WhileLoop {
    static void main(String[] args) {
        int num = 2;

        while(num * num <= 500){
            num++;
        }
        System.out.println("The first Number is: "+num);
    }
}
