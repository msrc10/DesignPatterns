package Creational.Singleton;

public class mtLogger {
    private static volatile mtLogger instance = null;
    
    private mtLogger(){ //private constructor so that no external object instantiation
    }

    public static mtLogger getLogger(){
        //This outer if statement is for avoiding waiting of threads, because without this
        //many threads will wait near synchronized and causes perfomance issue.
        // Same perfomance issue happens when we write synchronised method.
        if(instance==null){   
           synchronized(mtLogger.class){
                if(instance==null){
                   instance = new mtLogger();
                }
            }
        } 
        return instance;
    }

    public void log(){
        System.out.println("logging started in:"+ instance);
    }
}

/*

| Concept        | Meaning                       |
| -------------- | ----------------------------- |
| `volatile`     | Prevents memory reordering    |
| `synchronized` | Only one thread executes      |
| `.class`       | Class object used for locking |
| Double Check   | Avoid unnecessary locking     |

 */