package Creational.Singleton;

public class main {
    public static void main (String Args[]){
        logger l1 = logger.getLogger();
        l1.log();
        logger l2 = logger.getLogger();
        l2.log();

        mtLogger l3 = mtLogger.getLogger();
        l3.log();
        mtLogger l4 = mtLogger.getLogger();
        l4.log();

    }
}
