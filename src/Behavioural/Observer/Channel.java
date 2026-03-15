package Behavioural.Observer;

import java.util.*;

interface Channel {
    void addSubscriber(youtubeSubscriber subscriber);
    void removeSubscriber(youtubeSubscriber subscriber);
    void notifySubscribers(String video);
    void uploadVideo(String video);
}

class youtubeChannel implements Channel{
    List<youtubeSubscriber>subscribers = new ArrayList<>();
    List<String>videos = new ArrayList<>();

    @Override
    public void addSubscriber(youtubeSubscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(youtubeSubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String video) {
      for(youtubeSubscriber subscriber: subscribers){
        subscriber.update(video);
      }
    }

    @Override
    public void uploadVideo(String video) {
        videos.add(video);
        notifySubscribers(video);
    }
    
}
