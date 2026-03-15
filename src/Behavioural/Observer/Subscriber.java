package Behavioural.Observer;

interface youtubeSubscriber {
    void update(String video);
}

class notificationSubscriber implements youtubeSubscriber{
    private String name;
    notificationSubscriber(String name){
        this.name = name;
    }
    @Override
    public void update(String video) {
        System.out.println(this.name +"notified" + video);
    }
}

class emailSubscriber implements youtubeSubscriber{
    private String email;
    emailSubscriber(String email){
        this.email = email;
    }
    @Override
    public void update(String video) {
        System.out.println( video + "mailed to" + this.email);
    }
}

class msgSubscriber implements youtubeSubscriber{
    private String name;
    msgSubscriber(String name){
        this.name = name;
    }
    @Override
    public void update(String video) {
        System.out.println(this.name +"got message" + video);
    }
}
