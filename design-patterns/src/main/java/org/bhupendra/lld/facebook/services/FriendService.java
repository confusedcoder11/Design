package org.bhupendra.lld.facebook.services;

import lombok.Getter;
import org.bhupendra.lld.facebook.models.FriendRequest;
import org.bhupendra.lld.facebook.models.User;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public class FriendService {
    private ConcurrentHashMap<String, FriendRequest> friendRequests = new ConcurrentHashMap<>();

    public void sendFriendRequest(User sender, User receiver) {
        FriendRequest friendRequest=new FriendRequest(UUID.randomUUID().toString(),sender.getId(),receiver.getId());
        friendRequests.put(friendRequest.getId(), friendRequest);
    }

    public void respondToFriendRequest(FriendRequest friendRequest,boolean accept, User sender,User receiver) {
        if(accept) {
            friendRequest.accept();
            sender.addFriend(receiver);
            receiver.addFriend(sender);
            System.out.println("Friend request accepted from " + sender.getName() + " to " + receiver.getName());
        }else{
            friendRequest.decline();
        }
    }


}
