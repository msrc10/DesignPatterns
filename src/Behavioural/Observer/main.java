package Behavioural.Observer;

public class main {
    public static void main(String Args[]){

        Channel channel = new youtubeChannel();
        
        youtubeSubscriber ramu = new notificationSubscriber("ramu");
        youtubeSubscriber gannu = new emailSubscriber("gannuroxx@gmail.com");
        youtubeSubscriber sahithi = new msgSubscriber("sahithi");

        channel.addSubscriber(sahithi);
        channel.addSubscriber(ramu);
        channel.addSubscriber(gannu);

        channel.uploadVideo("Dhurrandhar Cinema");

    }
}
