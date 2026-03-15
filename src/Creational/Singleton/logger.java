package Creational.Singleton;

public class logger{
    private static logger Logger = null;
    
    private logger(){ //private constructor so that no external object instantiation
    }

    public static logger getLogger(){
        if(Logger==null){
            Logger = new logger();
        }
        return Logger;
    }

    public void log(){
        System.out.println("logging started in:"+ Logger);
    }
}

// public class logger {
// public logger log(){
//     return new logger();
// }
// returns new logger always
// }
