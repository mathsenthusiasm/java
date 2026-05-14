public class test {
    public static void main(String[] args){
        System.out.println("main method");
        int a=1,b=0,c;
       try{c=a/b;
        System.out.println(c);
       }
       catch(Exception e){
        System.out.println("can't divide by zero");
       }
        System.out.println("main method end");
        

    }
    
}
