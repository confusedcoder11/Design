package org.bhupendra.lld.facebook.models;


import lombok.Getter;

@Getter
public class FriendRequest {
    private String id;
    private String senderId;
    private String recipientId;
    private FriendRequestStatus status;

    public FriendRequest(String id, String senderId, String recipientId) {
        this.id = id;
        this.senderId = senderId;
        this.recipientId = recipientId;
        status = FriendRequestStatus.PENDING;
    }

    public void updateStatus(FriendRequestStatus status) {
        this.status = status;
    }

    public void decline(){
        this.status = FriendRequestStatus.DECLINED;
    }

    public void accept(){
        this.status = FriendRequestStatus.ACCEPTED;
    }

}
